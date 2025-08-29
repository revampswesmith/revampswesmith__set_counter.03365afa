import util.Set;

public class MyClassNew {

    public Set<Integer> intSet;
    public int cachedSize;

    public MyClassNew() {
        this.intSet = new Set<>();
        this.cachedSize = 0;
    }

    public MyClassNew(Set<Integer> v0, int v1) {
        this.intSet = v0;
        this.cachedSize = v1;
    }

    public int size() {
        return cachedSize;
    }

    public void add(Integer value) {
        if (!intSet.contains(value)) {
            intSet.add(value);
            cachedSize++;
        }
        return;
    }

    public void remove(Integer value) {
        if (intSet.contains(value)) {
            intSet.remove(value);
            cachedSize--;
        }
        return;
    }

}
