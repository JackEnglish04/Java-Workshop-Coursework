public class ObjectContainer<T>
{
    private T value;
    private static int readCount = 0;

    public ObjectContainer(T value)
    {
        this.value = value;
    }

    public T get()
    {
        readCount++;
        return value;
    }

    public static int getReadCount()
    {
        return readCount;
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ObjectContainer<?> other = (ObjectContainer<?>) obj;
        return value.equals(other.value);
    }

    @Override
    public int hashCode()
    {
        return value.hashCode();
    }
}
