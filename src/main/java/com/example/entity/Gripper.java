package com.example.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * gripper
 * @author 
 */
public class Gripper implements Serializable {
    private String grippername;

    private String gripperheight;

    private String md5;

    private String ismatch;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date updatetime;

    private String componentdata;

    private static final long serialVersionUID = 1L;

    public String getGrippername() {
        return grippername;
    }

    public void setGrippername(String grippername) {
        this.grippername = grippername;
    }

    public String getGripperheight() {
        return gripperheight;
    }

    public void setGripperheight(String gripperheight) {
        this.gripperheight = gripperheight;
    }

    public String getMd5() {
        return md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public String getIsmatch() {
        return ismatch;
    }

    public void setIsmatch(String ismatch) {
        this.ismatch = ismatch;
    }

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public String getComponentdata() {
        return componentdata;
    }

    public void setComponentdata(String componentdata) {
        this.componentdata = componentdata;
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
        Gripper other = (Gripper) that;
        return (this.getGrippername() == null ? other.getGrippername() == null : this.getGrippername().equals(other.getGrippername()))
            && (this.getGripperheight() == null ? other.getGripperheight() == null : this.getGripperheight().equals(other.getGripperheight()))
            && (this.getMd5() == null ? other.getMd5() == null : this.getMd5().equals(other.getMd5()))
            && (this.getIsmatch() == null ? other.getIsmatch() == null : this.getIsmatch().equals(other.getIsmatch()))
            && (this.getUpdatetime() == null ? other.getUpdatetime() == null : this.getUpdatetime().equals(other.getUpdatetime()))
            && (this.getComponentdata() == null ? other.getComponentdata() == null : this.getComponentdata().equals(other.getComponentdata()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getGrippername() == null) ? 0 : getGrippername().hashCode());
        result = prime * result + ((getGripperheight() == null) ? 0 : getGripperheight().hashCode());
        result = prime * result + ((getMd5() == null) ? 0 : getMd5().hashCode());
        result = prime * result + ((getIsmatch() == null) ? 0 : getIsmatch().hashCode());
        result = prime * result + ((getUpdatetime() == null) ? 0 : getUpdatetime().hashCode());
        result = prime * result + ((getComponentdata() == null) ? 0 : getComponentdata().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", grippername=").append(grippername);
        sb.append(", gripperheight=").append(gripperheight);
        sb.append(", md5=").append(md5);
        sb.append(", ismatch=").append(ismatch);
        sb.append(", updatetime=").append(updatetime);
        sb.append(", componentdata=").append(componentdata);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}