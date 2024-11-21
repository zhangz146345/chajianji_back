package com.example.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * fixture
 * @author 
 */
public class Fixture implements Serializable {
    private String fixturename;

    private String fixturetype;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date updatetime;

    private String location;

    private static final long serialVersionUID = 1L;

    public String getFixturename() {
        return fixturename;
    }

    public void setFixturename(String fixturename) {
        this.fixturename = fixturename;
    }

    public String getFixturetype() {
        return fixturetype;
    }

    public void setFixturetype(String fixturetype) {
        this.fixturetype = fixturetype;
    }

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        Fixture other = (Fixture) that;
        return (this.getFixturename() == null ? other.getFixturename() == null : this.getFixturename().equals(other.getFixturename()))
            && (this.getFixturetype() == null ? other.getFixturetype() == null : this.getFixturetype().equals(other.getFixturetype()))
            && (this.getUpdatetime() == null ? other.getUpdatetime() == null : this.getUpdatetime().equals(other.getUpdatetime()))
            && (this.getLocation() == null ? other.getLocation() == null : this.getLocation().equals(other.getLocation()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getFixturename() == null) ? 0 : getFixturename().hashCode());
        result = prime * result + ((getFixturetype() == null) ? 0 : getFixturetype().hashCode());
        result = prime * result + ((getUpdatetime() == null) ? 0 : getUpdatetime().hashCode());
        result = prime * result + ((getLocation() == null) ? 0 : getLocation().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", fixturename=").append(fixturename);
        sb.append(", fixturetype=").append(fixturetype);
        sb.append(", updatetime=").append(updatetime);
        sb.append(", location=").append(location);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}