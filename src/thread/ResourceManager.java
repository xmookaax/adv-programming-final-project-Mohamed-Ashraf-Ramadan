package thread;

public class ResourceManager {
    private final Object gradeLock = new Object();
    private final Object reportLock = new Object();

    public void safeOperation() {
        synchronized (gradeLock) {
            System.out.println("Locked gradeLock");
            synchronized (reportLock) {
                System.out.println("Locked reportLock");
                System.out.println("Safe operation completed without deadlock");
            }
        }
    }

    public void DeadLockComment() {
        System.out.println("Deadlock can happen if one thread locks gradeLock then reportLock,");
        System.out.println("while another thread locks reportLock then gradeLock.");
        System.out.println("We prevent that by always locking in the same order.");
    }
}
