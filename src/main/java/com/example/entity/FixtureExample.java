package com.example.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FixtureExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    private Integer limit;

    private Long offset;

    public FixtureExample() {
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

        public Criteria andFixturenameIsNull() {
            addCriterion("FIXTURENAME is null");
            return (Criteria) this;
        }

        public Criteria andFixturenameIsNotNull() {
            addCriterion("FIXTURENAME is not null");
            return (Criteria) this;
        }

        public Criteria andFixturenameEqualTo(String value) {
            addCriterion("FIXTURENAME =", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameNotEqualTo(String value) {
            addCriterion("FIXTURENAME <>", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameGreaterThan(String value) {
            addCriterion("FIXTURENAME >", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameGreaterThanOrEqualTo(String value) {
            addCriterion("FIXTURENAME >=", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameLessThan(String value) {
            addCriterion("FIXTURENAME <", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameLessThanOrEqualTo(String value) {
            addCriterion("FIXTURENAME <=", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameLike(String value) {
            addCriterion("FIXTURENAME like", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameNotLike(String value) {
            addCriterion("FIXTURENAME not like", value, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameIn(List<String> values) {
            addCriterion("FIXTURENAME in", values, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameNotIn(List<String> values) {
            addCriterion("FIXTURENAME not in", values, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameBetween(String value1, String value2) {
            addCriterion("FIXTURENAME between", value1, value2, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturenameNotBetween(String value1, String value2) {
            addCriterion("FIXTURENAME not between", value1, value2, "fixturename");
            return (Criteria) this;
        }

        public Criteria andFixturewidthIsNull() {
            addCriterion("FIXTUREWIDTH is null");
            return (Criteria) this;
        }

        public Criteria andFixturewidthIsNotNull() {
            addCriterion("FIXTUREWIDTH is not null");
            return (Criteria) this;
        }

        public Criteria andFixturewidthEqualTo(String value) {
            addCriterion("FIXTUREWIDTH =", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthNotEqualTo(String value) {
            addCriterion("FIXTUREWIDTH <>", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthGreaterThan(String value) {
            addCriterion("FIXTUREWIDTH >", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthGreaterThanOrEqualTo(String value) {
            addCriterion("FIXTUREWIDTH >=", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthLessThan(String value) {
            addCriterion("FIXTUREWIDTH <", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthLessThanOrEqualTo(String value) {
            addCriterion("FIXTUREWIDTH <=", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthLike(String value) {
            addCriterion("FIXTUREWIDTH like", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthNotLike(String value) {
            addCriterion("FIXTUREWIDTH not like", value, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthIn(List<String> values) {
            addCriterion("FIXTUREWIDTH in", values, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthNotIn(List<String> values) {
            addCriterion("FIXTUREWIDTH not in", values, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthBetween(String value1, String value2) {
            addCriterion("FIXTUREWIDTH between", value1, value2, "fixturewidth");
            return (Criteria) this;
        }

        public Criteria andFixturewidthNotBetween(String value1, String value2) {
            addCriterion("FIXTUREWIDTH not between", value1, value2, "fixturewidth");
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

        public Criteria andLocationIsNull() {
            addCriterion("`LOCATION` is null");
            return (Criteria) this;
        }

        public Criteria andLocationIsNotNull() {
            addCriterion("`LOCATION` is not null");
            return (Criteria) this;
        }

        public Criteria andLocationEqualTo(String value) {
            addCriterion("`LOCATION` =", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationNotEqualTo(String value) {
            addCriterion("`LOCATION` <>", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationGreaterThan(String value) {
            addCriterion("`LOCATION` >", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationGreaterThanOrEqualTo(String value) {
            addCriterion("`LOCATION` >=", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationLessThan(String value) {
            addCriterion("`LOCATION` <", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationLessThanOrEqualTo(String value) {
            addCriterion("`LOCATION` <=", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationLike(String value) {
            addCriterion("`LOCATION` like", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationNotLike(String value) {
            addCriterion("`LOCATION` not like", value, "location");
            return (Criteria) this;
        }

        public Criteria andLocationIn(List<String> values) {
            addCriterion("`LOCATION` in", values, "location");
            return (Criteria) this;
        }

        public Criteria andLocationNotIn(List<String> values) {
            addCriterion("`LOCATION` not in", values, "location");
            return (Criteria) this;
        }

        public Criteria andLocationBetween(String value1, String value2) {
            addCriterion("`LOCATION` between", value1, value2, "location");
            return (Criteria) this;
        }

        public Criteria andLocationNotBetween(String value1, String value2) {
            addCriterion("`LOCATION` not between", value1, value2, "location");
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