package Set.hashset;

public class Students {
	int id;
    String name;
    int age;

    public Students(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    
    @Override
	public String toString() {
		return "Students [id=" + id + ", name=" + name + ", age=" + age + "]";
	}

	public int hashCode() {
        return id;
    }
    public boolean equals(Object obj) {
        if ((obj instanceof Students)) {
            Students s = (Students) obj;
            if (this.id == s.id) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}



