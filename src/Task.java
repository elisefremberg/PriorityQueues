// Name: Elise Fremberg
// Computing ID: kae6ja@virginia.edu
// Homework Name: HW12 - Priority Queues
// Resources used: ChatGPT (GBT-5) for debugging

public class Task implements Comparable <Task>{

    //attributes
    private int priority;
    private String name;

    //constructor w/ default priority one
    public Task(String name){
        this.name = name;
        priority = 1;
    }

    //constructor
    public Task(String name, int priority){
        this.name = name;
        this.priority = priority;
    }

    //getters/setters for name attribute
    //getter
    public String getName(){
        return name;
    }
    //setter
    public void setName(String name){
        this.name = name;
    }

    //getters/setters for priority attribute
    //getter
    public int getPriority(){
        return priority;
    }
    //setter
    public void setPriority(int priority){
        this.priority = priority;
    }

    //need to override and implement compareTo()
    //compares tasks based on each other's priority (higher priority first)
    @Override
    public int compareTo(Task o){
        //positive if this task has a higher priority, negative if lower, zero if equal
        int compare = this.priority - o.priority;
        return compare;
    }

    //override the toString so it prints what we actually want it to and in the format we want
    @Override
    public String toString(){
        String s = "[ " + name + ", "+ priority + " ]";
        return s;
    }

    //override the equals to check if name and prioirty match
    @Override
    public boolean equals(Object o){
        //if o is null, false
        if (o == null){
            return false;
        }
        //if o is an alias of this, true
        if (o == this){
            return true;
        }
        //if o is not a Task object return false
        if (!(o instanceof Task)){
            return false;
        }
        else{
            //typecast o to Task object
            Task t = (Task) o;
            //compare data
            if (name.equals(t.name) && priority == t.priority){
                return true;
            }
            else{
                return false;
            }
        }
    }




}
