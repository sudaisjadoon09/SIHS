// =====================================================
// OOP CONCEPT: ABSTRACT CLASS + ENCAPSULATION
// =====================================================


public abstract class Person {

    // ENCAPSULATION: fields are private
    private String name;
    private int    age;
    private String phone;

    // CONSTRUCTOR
    public Person(String name, int age, String phone) {
        this.name  = name;   // "this.name" = the field, "name" = the parameter
        this.age   = age;
        this.phone = phone;
    }

    // ABSTRACT METHOD
    public abstract void showInfo();

    // GETTERS
    public String getName()  { return name;  }
    public int    getAge()   { return age;   }
    public String getPhone() { return phone; }

    // SETTERS
    public void setName(String name)   { this.name  = name;  }
    public void setAge(int age)        { this.age   = age;   }
    public void setPhone(String phone) { this.phone = phone; }
}
