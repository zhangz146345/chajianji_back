package com.example.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ChipExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    private Integer limit;

    private Long offset;

    public ChipExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setOffset(Long offset) {
        this.offset = offset;
    }

    public Long getOffset() {
        return offset;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andChipcodeIsNull() {
            addCriterion("CHIPCODE is null");
            return (Criteria) this;
        }

        public Criteria andChipcodeIsNotNull() {
            addCriterion("CHIPCODE is not null");
            return (Criteria) this;
        }

        public Criteria andChipcodeEqualTo(String value) {
            addCriterion("CHIPCODE =", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeNotEqualTo(String value) {
            addCriterion("CHIPCODE <>", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeGreaterThan(String value) {
            addCriterion("CHIPCODE >", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeGreaterThanOrEqualTo(String value) {
            addCriterion("CHIPCODE >=", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeLessThan(String value) {
            addCriterion("CHIPCODE <", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeLessThanOrEqualTo(String value) {
            addCriterion("CHIPCODE <=", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeLike(String value) {
            addCriterion("CHIPCODE like", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeNotLike(String value) {
            addCriterion("CHIPCODE not like", value, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeIn(List<String> values) {
            addCriterion("CHIPCODE in", values, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeNotIn(List<String> values) {
            addCriterion("CHIPCODE not in", values, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeBetween(String value1, String value2) {
            addCriterion("CHIPCODE between", value1, value2, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipcodeNotBetween(String value1, String value2) {
            addCriterion("CHIPCODE not between", value1, value2, "chipcode");
            return (Criteria) this;
        }

        public Criteria andChipnoteIsNull() {
            addCriterion("CHIPNOTE is null");
            return (Criteria) this;
        }

        public Criteria andChipnoteIsNotNull() {
            addCriterion("CHIPNOTE is not null");
            return (Criteria) this;
        }

        public Criteria andChipnoteEqualTo(String value) {
            addCriterion("CHIPNOTE =", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteNotEqualTo(String value) {
            addCriterion("CHIPNOTE <>", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteGreaterThan(String value) {
            addCriterion("CHIPNOTE >", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteGreaterThanOrEqualTo(String value) {
            addCriterion("CHIPNOTE >=", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteLessThan(String value) {
            addCriterion("CHIPNOTE <", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteLessThanOrEqualTo(String value) {
            addCriterion("CHIPNOTE <=", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteLike(String value) {
            addCriterion("CHIPNOTE like", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteNotLike(String value) {
            addCriterion("CHIPNOTE not like", value, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteIn(List<String> values) {
            addCriterion("CHIPNOTE in", values, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteNotIn(List<String> values) {
            addCriterion("CHIPNOTE not in", values, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteBetween(String value1, String value2) {
            addCriterion("CHIPNOTE between", value1, value2, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipnoteNotBetween(String value1, String value2) {
            addCriterion("CHIPNOTE not between", value1, value2, "chipnote");
            return (Criteria) this;
        }

        public Criteria andChipwidthIsNull() {
            addCriterion("CHIPWIDTH is null");
            return (Criteria) this;
        }

        public Criteria andChipwidthIsNotNull() {
            addCriterion("CHIPWIDTH is not null");
            return (Criteria) this;
        }

        public Criteria andChipwidthEqualTo(String value) {
            addCriterion("CHIPWIDTH =", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthNotEqualTo(String value) {
            addCriterion("CHIPWIDTH <>", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthGreaterThan(String value) {
            addCriterion("CHIPWIDTH >", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthGreaterThanOrEqualTo(String value) {
            addCriterion("CHIPWIDTH >=", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthLessThan(String value) {
            addCriterion("CHIPWIDTH <", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthLessThanOrEqualTo(String value) {
            addCriterion("CHIPWIDTH <=", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthLike(String value) {
            addCriterion("CHIPWIDTH like", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthNotLike(String value) {
            addCriterion("CHIPWIDTH not like", value, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthIn(List<String> values) {
            addCriterion("CHIPWIDTH in", values, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthNotIn(List<String> values) {
            addCriterion("CHIPWIDTH not in", values, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthBetween(String value1, String value2) {
            addCriterion("CHIPWIDTH between", value1, value2, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipwidthNotBetween(String value1, String value2) {
            addCriterion("CHIPWIDTH not between", value1, value2, "chipwidth");
            return (Criteria) this;
        }

        public Criteria andChipheightIsNull() {
            addCriterion("CHIPHEIGHT is null");
            return (Criteria) this;
        }

        public Criteria andChipheightIsNotNull() {
            addCriterion("CHIPHEIGHT is not null");
            return (Criteria) this;
        }

        public Criteria andChipheightEqualTo(String value) {
            addCriterion("CHIPHEIGHT =", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightNotEqualTo(String value) {
            addCriterion("CHIPHEIGHT <>", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightGreaterThan(String value) {
            addCriterion("CHIPHEIGHT >", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightGreaterThanOrEqualTo(String value) {
            addCriterion("CHIPHEIGHT >=", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightLessThan(String value) {
            addCriterion("CHIPHEIGHT <", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightLessThanOrEqualTo(String value) {
            addCriterion("CHIPHEIGHT <=", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightLike(String value) {
            addCriterion("CHIPHEIGHT like", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightNotLike(String value) {
            addCriterion("CHIPHEIGHT not like", value, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightIn(List<String> values) {
            addCriterion("CHIPHEIGHT in", values, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightNotIn(List<String> values) {
            addCriterion("CHIPHEIGHT not in", values, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightBetween(String value1, String value2) {
            addCriterion("CHIPHEIGHT between", value1, value2, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipheightNotBetween(String value1, String value2) {
            addCriterion("CHIPHEIGHT not between", value1, value2, "chipheight");
            return (Criteria) this;
        }

        public Criteria andChipthinknessIsNull() {
            addCriterion("CHIPTHINKNESS is null");
            return (Criteria) this;
        }

        public Criteria andChipthinknessIsNotNull() {
            addCriterion("CHIPTHINKNESS is not null");
            return (Criteria) this;
        }

        public Criteria andChipthinknessEqualTo(String value) {
            addCriterion("CHIPTHINKNESS =", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessNotEqualTo(String value) {
            addCriterion("CHIPTHINKNESS <>", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessGreaterThan(String value) {
            addCriterion("CHIPTHINKNESS >", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessGreaterThanOrEqualTo(String value) {
            addCriterion("CHIPTHINKNESS >=", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessLessThan(String value) {
            addCriterion("CHIPTHINKNESS <", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessLessThanOrEqualTo(String value) {
            addCriterion("CHIPTHINKNESS <=", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessLike(String value) {
            addCriterion("CHIPTHINKNESS like", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessNotLike(String value) {
            addCriterion("CHIPTHINKNESS not like", value, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessIn(List<String> values) {
            addCriterion("CHIPTHINKNESS in", values, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessNotIn(List<String> values) {
            addCriterion("CHIPTHINKNESS not in", values, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessBetween(String value1, String value2) {
            addCriterion("CHIPTHINKNESS between", value1, value2, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChipthinknessNotBetween(String value1, String value2) {
            addCriterion("CHIPTHINKNESS not between", value1, value2, "chipthinkness");
            return (Criteria) this;
        }

        public Criteria andChippinheightIsNull() {
            addCriterion("CHIPPINHEIGHT is null");
            return (Criteria) this;
        }

        public Criteria andChippinheightIsNotNull() {
            addCriterion("CHIPPINHEIGHT is not null");
            return (Criteria) this;
        }

        public Criteria andChippinheightEqualTo(String value) {
            addCriterion("CHIPPINHEIGHT =", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightNotEqualTo(String value) {
            addCriterion("CHIPPINHEIGHT <>", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightGreaterThan(String value) {
            addCriterion("CHIPPINHEIGHT >", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightGreaterThanOrEqualTo(String value) {
            addCriterion("CHIPPINHEIGHT >=", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightLessThan(String value) {
            addCriterion("CHIPPINHEIGHT <", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightLessThanOrEqualTo(String value) {
            addCriterion("CHIPPINHEIGHT <=", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightLike(String value) {
            addCriterion("CHIPPINHEIGHT like", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightNotLike(String value) {
            addCriterion("CHIPPINHEIGHT not like", value, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightIn(List<String> values) {
            addCriterion("CHIPPINHEIGHT in", values, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightNotIn(List<String> values) {
            addCriterion("CHIPPINHEIGHT not in", values, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightBetween(String value1, String value2) {
            addCriterion("CHIPPINHEIGHT between", value1, value2, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andChippinheightNotBetween(String value1, String value2) {
            addCriterion("CHIPPINHEIGHT not between", value1, value2, "chippinheight");
            return (Criteria) this;
        }

        public Criteria andMd5IsNull() {
            addCriterion("MD5 is null");
            return (Criteria) this;
        }

        public Criteria andMd5IsNotNull() {
            addCriterion("MD5 is not null");
            return (Criteria) this;
        }

        public Criteria andMd5EqualTo(String value) {
            addCriterion("MD5 =", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5NotEqualTo(String value) {
            addCriterion("MD5 <>", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5GreaterThan(String value) {
            addCriterion("MD5 >", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5GreaterThanOrEqualTo(String value) {
            addCriterion("MD5 >=", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5LessThan(String value) {
            addCriterion("MD5 <", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5LessThanOrEqualTo(String value) {
            addCriterion("MD5 <=", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5Like(String value) {
            addCriterion("MD5 like", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5NotLike(String value) {
            addCriterion("MD5 not like", value, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5In(List<String> values) {
            addCriterion("MD5 in", values, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5NotIn(List<String> values) {
            addCriterion("MD5 not in", values, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5Between(String value1, String value2) {
            addCriterion("MD5 between", value1, value2, "md5");
            return (Criteria) this;
        }

        public Criteria andMd5NotBetween(String value1, String value2) {
            addCriterion("MD5 not between", value1, value2, "md5");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeIsNull() {
            addCriterion("UPDATETIME is null");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeIsNotNull() {
            addCriterion("UPDATETIME is not null");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeEqualTo(Date value) {
            addCriterion("UPDATETIME =", value, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeNotEqualTo(Date value) {
            addCriterion("UPDATETIME <>", value, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeGreaterThan(Date value) {
            addCriterion("UPDATETIME >", value, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeGreaterThanOrEqualTo(Date value) {
            addCriterion("UPDATETIME >=", value, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeLessThan(Date value) {
            addCriterion("UPDATETIME <", value, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeLessThanOrEqualTo(Date value) {
            addCriterion("UPDATETIME <=", value, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeIn(List<Date> values) {
            addCriterion("UPDATETIME in", values, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeNotIn(List<Date> values) {
            addCriterion("UPDATETIME not in", values, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeBetween(Date value1, Date value2) {
            addCriterion("UPDATETIME between", value1, value2, "updatetime");
            return (Criteria) this;
        }

        public Criteria andUpdatetimeNotBetween(Date value1, Date value2) {
            addCriterion("UPDATETIME not between", value1, value2, "updatetime");
            return (Criteria) this;
        }

        public Criteria andImagefileIsNull() {
            addCriterion("IMAGEFILE is null");
            return (Criteria) this;
        }

        public Criteria andImagefileIsNotNull() {
            addCriterion("IMAGEFILE is not null");
            return (Criteria) this;
        }

        public Criteria andImagefileEqualTo(String value) {
            addCriterion("IMAGEFILE =", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileNotEqualTo(String value) {
            addCriterion("IMAGEFILE <>", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileGreaterThan(String value) {
            addCriterion("IMAGEFILE >", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileGreaterThanOrEqualTo(String value) {
            addCriterion("IMAGEFILE >=", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileLessThan(String value) {
            addCriterion("IMAGEFILE <", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileLessThanOrEqualTo(String value) {
            addCriterion("IMAGEFILE <=", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileLike(String value) {
            addCriterion("IMAGEFILE like", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileNotLike(String value) {
            addCriterion("IMAGEFILE not like", value, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileIn(List<String> values) {
            addCriterion("IMAGEFILE in", values, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileNotIn(List<String> values) {
            addCriterion("IMAGEFILE not in", values, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileBetween(String value1, String value2) {
            addCriterion("IMAGEFILE between", value1, value2, "imagefile");
            return (Criteria) this;
        }

        public Criteria andImagefileNotBetween(String value1, String value2) {
            addCriterion("IMAGEFILE not between", value1, value2, "imagefile");
            return (Criteria) this;
        }

        public Criteria andGripperfileIsNull() {
            addCriterion("GRIPPERFILE is null");
            return (Criteria) this;
        }

        public Criteria andGripperfileIsNotNull() {
            addCriterion("GRIPPERFILE is not null");
            return (Criteria) this;
        }

        public Criteria andGripperfileEqualTo(String value) {
            addCriterion("GRIPPERFILE =", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileNotEqualTo(String value) {
            addCriterion("GRIPPERFILE <>", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileGreaterThan(String value) {
            addCriterion("GRIPPERFILE >", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileGreaterThanOrEqualTo(String value) {
            addCriterion("GRIPPERFILE >=", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileLessThan(String value) {
            addCriterion("GRIPPERFILE <", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileLessThanOrEqualTo(String value) {
            addCriterion("GRIPPERFILE <=", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileLike(String value) {
            addCriterion("GRIPPERFILE like", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileNotLike(String value) {
            addCriterion("GRIPPERFILE not like", value, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileIn(List<String> values) {
            addCriterion("GRIPPERFILE in", values, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileNotIn(List<String> values) {
            addCriterion("GRIPPERFILE not in", values, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileBetween(String value1, String value2) {
            addCriterion("GRIPPERFILE between", value1, value2, "gripperfile");
            return (Criteria) this;
        }

        public Criteria andGripperfileNotBetween(String value1, String value2) {
            addCriterion("GRIPPERFILE not between", value1, value2, "gripperfile");
            return (Criteria) this;
        }
    }

    /**
     */
    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}