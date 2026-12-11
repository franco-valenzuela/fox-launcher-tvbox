package android.content.pm;

/**
 * Copy of the framework's hidden AIDL interface, so the launcher can ask Android 7.1 for an
 * app's size (PackageManager.getPackageSizeInfo, also hidden). At run time the framework's own
 * class is loaded first and this copy is not used; it only lets the code compile.
 */
public interface IPackageStatsObserver extends android.os.IInterface {

    void onGetStatsCompleted(PackageStats pStats, boolean succeeded) throws android.os.RemoteException;

    abstract class Stub extends android.os.Binder implements IPackageStatsObserver {
        private static final String DESCRIPTOR = "android.content.pm.IPackageStatsObserver";
        static final int TRANSACTION_onGetStatsCompleted = android.os.IBinder.FIRST_CALL_TRANSACTION;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        @Override
        public android.os.IBinder asBinder() {
            return this;
        }

        @Override
        protected boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags)
                throws android.os.RemoteException {
            if (code == TRANSACTION_onGetStatsCompleted) {
                data.enforceInterface(DESCRIPTOR);
                PackageStats stats = data.readInt() != 0 ? PackageStats.CREATOR.createFromParcel(data) : null;
                onGetStatsCompleted(stats, data.readInt() != 0);
                return true;
            }
            return super.onTransact(code, data, reply, flags);
        }
    }
}
