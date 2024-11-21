package com.example.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * chip
 * @author 
 */
public class Chip implements Serializable {
    private String chipcode;

    private String chipnote;

    private String chipwidth;

    private String chipheight;

    private String chipthinkness;

    private String chippinheight;

    private String md5;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date updatetime;

    private String imagefile;

    private String gripperfile;

    private String fixturename;

    private String fixturewidth;

    private String fixturewidthcode;

    private static final long serialVersionUID = 1L;

    public String getChipcode() {
        return chipcode;
    }

    public void setChipcode(String chipcode) {
        this.chipcode = chipcode;
    }

    public String getChipnote() {
        return chipnote;
    }

    public void setChipnote(String chipnote) {
        this.chipnote = chipnote;
    }

    public String getChipwidth() {
        return chipwidth;
    }

    public void setChipwidth(String chipwidth) {
        this.chipwidth = chipwidth;
    }

    public String getChipheight() {
        return chipheight;
    }

    public void setChipheight(String chipheight) {
        this.chipheight = chipheight;
    }

    public String getChipthinkness() {
        return chipthinkness;
    }

    public void setChipthinkness(String chipthinkness) {
        this.chipthinkness = chipthinkness;
    }

    public String getChippinheight() {
        return chippinheight;
    }

    public void setChippinheight(String chippinheight) {
        this.chippinheight = chippinheight;
    }

    public String getMd5() {
        return md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public String getImagefile() {
        return imagefile;
    }

    public void setImagefile(String imagefile) {
        this.imagefile = imagefile;
    }

    public String getGripperfile() {
        return gripperfile;
    }

    public void setGripperfile(String gripperfile) {
        this.gripperfile = gripperfile;
    }

    public String getFixturename() {return fixturename;}

    public void setFixturename(String fixturename) {this.fixturename = fixturename;}

    public String getFixturewidth() {return fixturewidth;}

    public void setFixturewidth(String fixturewidth) {this.fixturewidth = fixturewidth;}

    public String getFixturewidthcode() {return fixturewidthcode;}

    public void setFixturewidthcode(String fixturewidthcode) {this.fixturewidthcode = fixturewidthcode;}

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
        Chip other = (Chip) that;
        return (this.getChipcode() == null ? other.getChipcode() == null : this.getChipcode().equals(other.getChipcode()))
            && (this.getChipnote() == null ? other.getChipnote() == null : this.getChipnote().equals(other.getChipnote()))
            && (this.getChipwidth() == null ? other.getChipwidth() == null : this.getChipwidth().equals(other.getChipwidth()))
            && (this.getChipheight() == null ? other.getChipheight() == null : this.getChipheight().equals(other.getChipheight()))
            && (this.getChipthinkness() == null ? other.getChipthinkness() == null : this.getChipthinkness().equals(other.getChipthinkness()))
            && (this.getChippinheight() == null ? other.getChippinheight() == null : this.getChippinheight().equals(other.getChippinheight()))
            && (this.getMd5() == null ? other.getMd5() == null : this.getMd5().equals(other.getMd5()))
            && (this.getUpdatetime() == null ? other.getUpdatetime() == null : this.getUpdatetime().equals(other.getUpdatetime()))
            && (this.getImagefile() == null ? other.getImagefile() == null : this.getImagefile().equals(other.getImagefile()))
            && (this.getGripperfile() == null ? other.getGripperfile() == null : this.getGripperfile().equals(other.getGripperfile()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getChipcode() == null) ? 0 : getChipcode().hashCode());
        result = prime * result + ((getChipnote() == null) ? 0 : getChipnote().hashCode());
        result = prime * result + ((getChipwidth() == null) ? 0 : getChipwidth().hashCode());
        result = prime * result + ((getChipheight() == null) ? 0 : getChipheight().hashCode());
        result = prime * result + ((getChipthinkness() == null) ? 0 : getChipthinkness().hashCode());
        result = prime * result + ((getChippinheight() == null) ? 0 : getChippinheight().hashCode());
        result = prime * result + ((getMd5() == null) ? 0 : getMd5().hashCode());
        result = prime * result + ((getUpdatetime() == null) ? 0 : getUpdatetime().hashCode());
        result = prime * result + ((getImagefile() == null) ? 0 : getImagefile().hashCode());
        result = prime * result + ((getGripperfile() == null) ? 0 : getGripperfile().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", chipcode=").append(chipcode);
        sb.append(", chipnote=").append(chipnote);
        sb.append(", chipwidth=").append(chipwidth);
        sb.append(", chipheight=").append(chipheight);
        sb.append(", chipthinkness=").append(chipthinkness);
        sb.append(", chippinheight=").append(chippinheight);
        sb.append(", md5=").append(md5);
        sb.append(", updatetime=").append(updatetime);
        sb.append(", imagefile=").append(imagefile);
        sb.append(", gripperfile=").append(gripperfile);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}