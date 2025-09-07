package com.coding.opps.encapsulation;

import java.util.Objects;

public class EncapsulationEx {

    private int id;
    private String name;

    public EncapsulationEx() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if(id>=0)
            this.id = id;
    }
    public void setName(String name) {
        if(!name.isEmpty() && name!=null)
            this.name = name;
    }

    public String getName() {
        return name;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        EncapsulationEx that = (EncapsulationEx) o;
        return getId() == that.getId() && Objects.equals(getName(), that.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getName());
    }

    @Override
    public String toString() {
        return "EncapsulationEx{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
