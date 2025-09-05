package vn.iotstar.model;

public class Category {
	private int cateid;
	private String catename;
	private String icon;

	public int getCateid() {
		return cateid;
	}

	public void setCateid(int cateid) {
		this.cateid = cateid;
	}

	public String getCatename() {
		return catename;
	}

	public void setCatename(String catename) {
		this.catename = catename;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public Category(int cateid, String catename, String icon) {
		super();
		this.cateid = cateid;
		this.catename = catename;
		this.icon = icon;
	}

	public int getId() {
		return this.cateid;
	}

	public void setId(int id) {
		this.cateid = id;
	}

	public String getName() {
		return this.catename;
	}

	public void setName(String name) {
		this.catename = name;
	}

}
