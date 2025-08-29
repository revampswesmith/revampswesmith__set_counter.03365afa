import util.Set;

public class MyClassOrig {

    public Set<Integer> ints;

    public MyClassOrig() {
        ints = new Set<>();
    }

    public int size() {
        return ints.size();
    }

    public void add(Integer value) {
        ints.add(value);
    }

    public void remove(Integer value) {
        ints.remove(value);
    }

}
