package com.example.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GripperExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    private Integer limit;

    private Long offset;

    public GripperExample() {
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

        public Criteria andGrippernameIsNull() {
            addCriterion("GRIPPERNAME is null");
            return (Criteria) this;
        }

        public Criteria andGrippernameIsNotNull() {
            addCriterion("GRIPPERNAME is not null");
            return (Criteria) this;
        }

        public Criteria andGrippernameEqualTo(String value) {
            addCriterion("GRIPPERNAME =", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameNotEqualTo(String value) {
            addCriterion("GRIPPERNAME <>", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameGreaterThan(String value) {
            addCriterion("GRIPPERNAME >", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameGreaterThanOrEqualTo(String value) {
            addCriterion("GRIPPERNAME >=", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameLessThan(String value) {
            addCriterion("GRIPPERNAME <", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameLessThanOrEqualTo(String value) {
            addCriterion("GRIPPERNAME <=", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameLike(String value) {
            addCriterion("GRIPPERNAME like", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameNotLike(String value) {
            addCriterion("GRIPPERNAME not like", value, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameIn(List<String> values) {
            addCriterion("GRIPPERNAME in", values, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameNotIn(List<String> values) {
            addCriterion("GRIPPERNAME not in", values, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameBetween(String value1, String value2) {
            addCriterion("GRIPPERNAME between", value1, value2, "grippername");
            return (Criteria) this;
        }

        public Criteria andGrippernameNotBetween(String value1, String value2) {
            addCriterion("GRIPPERNAME not between", value1, value2, "grippername");
            return (Criteria) this;
        }

        public Criteria andGripperheightIsNull() {
            addCriterion("GRIPPERHEIGHT is null");
            return (Criteria) this;
        }

        public Criteria andGripperheightIsNotNull() {
            addCriterion("GRIPPERHEIGHT is not null");
            return (Criteria) this;
        }

        public Criteria andGripperheightEqualTo(String value) {
            addCriterion("GRIPPERHEIGHT =", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightNotEqualTo(String value) {
            addCriterion("GRIPPERHEIGHT <>", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightGreaterThan(String value) {
            addCriterion("GRIPPERHEIGHT >", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightGreaterThanOrEqualTo(String value) {
            addCriterion("GRIPPERHEIGHT >=", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightLessThan(String value) {
            addCriterion("GRIPPERHEIGHT <", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightLessThanOrEqualTo(String value) {
            addCriterion("GRIPPERHEIGHT <=", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightLike(String value) {
            addCriterion("GRIPPERHEIGHT like", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightNotLike(String value) {
            addCriterion("GRIPPERHEIGHT not like", value, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightIn(List<String> values) {
            addCriterion("GRIPPERHEIGHT in", values, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightNotIn(List<String> values) {
            addCriterion("GRIPPERHEIGHT not in", values, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightBetween(String value1, String value2) {
            addCriterion("GRIPPERHEIGHT between", value1, value2, "gripperheight");
            return (Criteria) this;
        }

        public Criteria andGripperheightNotBetween(String value1, String value2) {
            addCriterion("GRIPPERHEIGHT not between", value1, value2, "gripperheight");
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

        public Criteria andIsmatchIsNull() {
            addCriterion("ISMATCH is null");
            return (Criteria) this;
        }

        public Criteria andIsmatchIsNotNull() {
            addCriterion("ISMATCH is not null");
            return (Criteria) this;
        }

        public Criteria andIsmatchEqualTo(String value) {
            addCriterion("ISMATCH =", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchNotEqualTo(String value) {
            addCriterion("ISMATCH <>", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchGreaterThan(String value) {
            addCriterion("ISMATCH >", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchGreaterThanOrEqualTo(String value) {
            addCriterion("ISMATCH >=", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchLessThan(String value) {
            addCriterion("ISMATCH <", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchLessThanOrEqualTo(String value) {
            addCriterion("ISMATCH <=", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchLike(String value) {
            addCriterion("ISMATCH like", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchNotLike(String value) {
            addCriterion("ISMATCH not like", value, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchIn(List<String> values) {
            addCriterion("ISMATCH in", values, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchNotIn(List<String> values) {
            addCriterion("ISMATCH not in", values, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchBetween(String value1, String value2) {
            addCriterion("ISMATCH between", value1, value2, "ismatch");
            return (Criteria) this;
        }

        public Criteria andIsmatchNotBetween(String value1, String value2) {
            addCriterion("ISMATCH not between", value1, value2, "ismatch");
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