package _27292.q3;

import java.util.Date;

// 1. Entity
public class Entity {
    private int id; private Date createdDate; private Date updatedDate;
    public Entity(int id, Date c, Date u){ if(id<=0) throw new IllegalArgumentException("id>0"); if(c==null||u==null) throw new IllegalArgumentException("dates not null"); this.id=id; this.createdDate=c; this.updatedDate=u;}
}
