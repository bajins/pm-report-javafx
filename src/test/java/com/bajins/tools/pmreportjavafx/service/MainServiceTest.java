package com.bajins.tools.pmreportjavafx.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * MainService SQL 构建逻辑单元测试
 * <p>针对 buildQuerySql 的纯字符串变换验证，不依赖数据库连接。
 * 核心场景：排产人为空时应移除排产人过滤（查询全部），而非保留硬编码范围或拼出 in ('')。</p>
 */
class MainServiceTest {

    /**
     * top CTE 中开发人员排产人过滤的占位文本（与 MAIN_SQL 保持一致）
     */
    private static final String ARRANGE_USERS_FILTER =
            "and emp.pm_arrange_user in ('PG1605125','PG1508090','PG1706192','PG1505071','PG2006471')";

    /**
     * ld CTE 中主担人排产人过滤的占位文本（与 MAIN_SQL 保持一致）
     */
    private static final String LEAD_ARRANGE_USERS_FILTER =
            "and pe.pm_arrange_user in ('PG1605125','PG1508090','PG1706192','PG1505071','PG2006471')";

    @Test
    void shouldRemoveArrangeUserFiltersWhenArrangeUsersBlank() {
        String sql = MainService.buildQuerySql(null, null, null, null);
        assertFalse(sql.contains(ARRANGE_USERS_FILTER), "排产人为空时 top CTE 不应保留排产人过滤");
        assertFalse(sql.contains(LEAD_ARRANGE_USERS_FILTER), "排产人为空时 ld CTE 不应保留主担排产人过滤");
    }

    @Test
    void shouldRemoveArrangeUserFiltersWhenArrangeUsersIsEmptyJoinedList() {
        // 控制器空选时 joining("','","('","')") 对空流产出 "('')"，服务层必须将其视为"查询全部"
        String sql = MainService.buildQuerySql(null, null, null, "('')");
        assertFalse(sql.contains(ARRANGE_USERS_FILTER), "空选拼出的 ('') 不应触发替换为 in ('') ");
        assertFalse(sql.contains(LEAD_ARRANGE_USERS_FILTER), "空选拼出的 ('') 不应保留主担排产人过滤");
    }

    @Test
    void shouldReplaceArrangeUserFilterWhenArrangeUsersProvided() {
        String sql = MainService.buildQuerySql(null, null, null, "('PG1','PG2')");
        assertTrue(sql.contains("and emp.pm_arrange_user in ('PG1','PG2')"), "指定排产人时应替换 top CTE 过滤");
        assertFalse(sql.contains(ARRANGE_USERS_FILTER), "指定排产人后不应残留默认排产人过滤");
        // 既有行为：指定排产人时 ld CTE 的主担过滤保持默认范围不参与替换
        assertTrue(sql.contains(LEAD_ARRANGE_USERS_FILTER), "主担排产人过滤应保持默认范围");
    }

    @Test
    void shouldApplyDateRangeWhenBothDatesProvided() {
        String sql = MainService.buildQuerySql("2026-11-01", "2026-11-30", null, null);
        assertTrue(sql.contains("and phl.created_date >= '2026-11-01 00:00:00' AND phl.created_date <= '2026-11-30 23:59:59'"),
                "同时提供起止日期时应替换为完整日期区间");
        assertFalse(sql.contains("2025-01-01"), "日期占位行被替换后不应残留占位日期");
    }

    @Test
    void shouldApplyProjectCodesWhenProvided() {
        String sql = MainService.buildQuerySql(null, null, "('PGKF2025')", null);
        assertTrue(sql.contains("and pnp.pm_project_code in ('PGKF2025')"), "指定项目编码时应替换 in 列表");
    }

    @Test
    void shouldKeepDatePlaceholderWhenDatesBlank() {
        String sql = MainService.buildQuerySql(null, null, null, null);
        assertTrue(sql.contains("2025-01-01"), "日期为空时应保留占位注释行（不限制日期）");
    }
}
