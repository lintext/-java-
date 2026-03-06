package com.springPrj1.pojo;

public class Users {

    private String id;

    private String username;

    private String password;

    private String sex;

    private Integer age;

    private String email;


    public String getId() {
        return id;
    }
    public void setId(String id){ this.id = id;}

    public String getPassword() {
        return password;
    }
    public void setPassword(String password){ this.password = password;}

    public String getUsername() {
        return username;
    }
    public void setUsername(String username){ this.username = username;}

    public String getSex() {return sex;}
    public void setSex(String sex){ this.sex = sex;}

    public String getEmail() {
        return email;
    }
    public void setEmail(String email){ this.email = email;}

    public Integer getAge() {
        return age;
    }
    public void setAge(long age){ this.age = Math.toIntExact(age);}


    @Override
    public String toString() {
        return "Users{" +
                "id='" + id + '\'' +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", sex='" + sex + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';
    }

}
