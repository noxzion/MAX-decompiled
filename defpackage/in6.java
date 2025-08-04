package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.IMediaControllerCallback;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class in6 implements jn6 {
    public IBinder c;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.c;
    }

    @Override // defpackage.jn6
    public final void f(cya cyaVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            if (cyaVar != null) {
                parcelObtain.writeInt(1);
                cyaVar.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.c.transact(3, parcelObtain, null, 1)) {
                int i = u38.d;
            }
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.jn6
    public final void onQueueTitleChanged(CharSequence charSequence) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            if (charSequence != null) {
                parcelObtain.writeInt(1);
                TextUtils.writeToParcel(charSequence, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.c.transact(6, parcelObtain, null, 1)) {
                int i = u38.d;
            }
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.jn6
    public final void onRepeatModeChanged(int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            parcelObtain.writeInt(i);
            if (!this.c.transact(9, parcelObtain, null, 1)) {
                int i2 = u38.d;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.jn6
    public final void onSessionDestroyed() {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            if (!this.c.transact(2, parcelObtain, null, 1)) {
                int i = u38.d;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.jn6
    public final void onShuffleModeChanged(int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            parcelObtain.writeInt(i);
            if (!this.c.transact(12, parcelObtain, null, 1)) {
                int i2 = u38.d;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.jn6
    public final void q(ArrayList arrayList) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            parcelObtain.writeTypedList(arrayList);
            if (!this.c.transact(5, parcelObtain, null, 1)) {
                int i = u38.d;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // defpackage.jn6
    public final void t(gja gjaVar) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            if (gjaVar != null) {
                parcelObtain.writeInt(1);
                gjaVar.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.c.transact(8, parcelObtain, null, 1)) {
                int i = u38.d;
            }
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.jn6
    public final void y0(a88 a88Var) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(IMediaControllerCallback.DESCRIPTOR);
            if (a88Var != null) {
                parcelObtain.writeInt(1);
                parcelObtain.writeBundle(a88Var.a);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.c.transact(4, parcelObtain, null, 1)) {
                int i = u38.d;
            }
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }
}
