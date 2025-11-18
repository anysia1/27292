import java.util.Date;

// 1 Entity
public class Entity {
	private final int id;
	private final Date createdDate;
	private final Date updatedDate;

	public Entity(int id, Date c, Date u){
		if(id<=0) throw new IllegalArgumentException("id>0");
		if(c==null||u==null) throw new IllegalArgumentException("dates not null");
		this.id = id;
		this.createdDate = c;
		this.updatedDate = u;
	}

	public int getId() { return id; }
	public Date getCreatedDate() { return createdDate; }
	public Date getUpdatedDate() { return updatedDate; }
}
