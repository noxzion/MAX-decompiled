package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.IMediaControllerCallback;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class u38 extends Binder implements jn6 {
    public static final /* synthetic */ int d = 0;
    public final WeakReference c;

    public u38(s48 s48Var) {
        attachInterface(this, IMediaControllerCallback.DESCRIPTOR);
        this.c = new WeakReference(s48Var);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.jn6
    public final void f(cya cyaVar) {
        s48 s48Var = (s48) this.c.get();
        if (s48Var != null) {
            s48Var.i(2, cyaVar, null);
        }
    }

    @Override // defpackage.jn6
    public final void onExtrasChanged(Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.jn6
    public final void onQueueTitleChanged(CharSequence charSequence) {
        throw new AssertionError();
    }

    @Override // defpackage.jn6
    public final void onRepeatModeChanged(int i) {
        s48 s48Var = (s48) this.c.get();
        if (s48Var != null) {
            s48Var.i(9, Integer.valueOf(i), null);
        }
    }

    @Override // defpackage.jn6
    public final void onSessionDestroyed() {
        throw new AssertionError();
    }

    @Override // defpackage.jn6
    public final void onShuffleModeChanged(int i) {
        s48 s48Var = (s48) this.c.get();
        if (s48Var != null) {
            s48Var.i(12, Integer.valueOf(i), null);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1598968902) {
            parcel2.getClass();
            parcel2.writeString(IMediaControllerCallback.DESCRIPTOR);
            return true;
        }
        WeakReference weakReference = this.c;
        switch (i) {
            case 1:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                String string = parcel.readString();
                Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
                s48 s48Var = (s48) weakReference.get();
                if (s48Var != null) {
                    s48Var.i(1, string, bundle);
                }
                return true;
            case 2:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                onSessionDestroyed();
                return true;
            case 3:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                f(parcel.readInt() != 0 ? cya.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 4:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                y0(parcel.readInt() != 0 ? a88.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 5:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                q(parcel.createTypedArrayList(sc8.CREATOR));
                return true;
            case 6:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                onQueueTitleChanged(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                return true;
            case 7:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                onExtrasChanged(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 8:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                t(parcel.readInt() != 0 ? gja.CREATOR.createFromParcel(parcel) : null);
                return true;
            case 9:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                onRepeatModeChanged(parcel.readInt());
                return true;
            case 10:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                parcel.readInt();
                return true;
            case 11:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                boolean z = parcel.readInt() != 0;
                s48 s48Var2 = (s48) weakReference.get();
                if (s48Var2 != null) {
                    s48Var2.i(11, Boolean.valueOf(z), null);
                }
                return true;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                onShuffleModeChanged(parcel.readInt());
                return true;
            case 13:
                parcel.enforceInterface(IMediaControllerCallback.DESCRIPTOR);
                s48 s48Var3 = (s48) weakReference.get();
                if (s48Var3 != null) {
                    s48Var3.i(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // defpackage.jn6
    public final void q(ArrayList arrayList) {
        throw new AssertionError();
    }

    @Override // defpackage.jn6
    public final void t(gja gjaVar) {
        throw new AssertionError();
    }

    @Override // defpackage.jn6
    public final void y0(a88 a88Var) {
        throw new AssertionError();
    }
}
