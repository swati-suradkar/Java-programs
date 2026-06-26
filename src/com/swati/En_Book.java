package com.swati;

class Books {
    private String name;
    private String authorname;
    private int id;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAuthorname() {   
    	return authorname;
    }
    public void setAuthorname(String authorname) {
        this.authorname = authorname;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
}

public class En_Book {
    public static void main(String[] args) {
        Books b = new Books();
        b.setName("swati");
        b.setAuthorname("james_goslin");
        b.setId(32);

        System.out.println(b.getName());
        System.out.println(b.getAuthorname());  
        System.out.println(b.getId());
    }
}
