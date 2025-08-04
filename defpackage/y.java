package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class y implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return z.b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new bm(parcel, null);
            case 2:
                return new aq0(parcel, (ClassLoader) null);
            case 3:
                return new sw2(parcel, null);
            case 4:
                return new pt3(parcel, null);
            case 5:
                return new fx5(parcel, null);
            case 6:
                return new yv7(parcel, null);
            case 7:
                return new v6c(parcel, null);
            case 8:
                return new rsc(parcel, null);
            case 9:
                return new bfd(parcel, (ClassLoader) null);
            case 10:
                return new tfe(parcel, null);
            case 11:
                return new ule(parcel, null);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new lbf(parcel, null);
            default:
                wbf wbfVar = new wbf(parcel, null);
                wbfVar.a = parcel.readInt();
                wbfVar.b = parcel.readInt();
                wbfVar.c = parcel.readParcelable(null);
                return wbfVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new z[i];
            case 1:
                return new bm[i];
            case 2:
                return new aq0[i];
            case 3:
                return new sw2[i];
            case 4:
                return new pt3[i];
            case 5:
                return new fx5[i];
            case 6:
                return new yv7[i];
            case 7:
                return new v6c[i];
            case 8:
                return new rsc[i];
            case 9:
                return new bfd[i];
            case 10:
                return new tfe[i];
            case 11:
                return new ule[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new lbf[i];
            default:
                return new wbf[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return z.b;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new bm(parcel, classLoader);
            case 2:
                return new aq0(parcel, classLoader);
            case 3:
                return new sw2(parcel, classLoader);
            case 4:
                return new pt3(parcel, classLoader);
            case 5:
                return new fx5(parcel, classLoader);
            case 6:
                return new yv7(parcel, classLoader);
            case 7:
                return new v6c(parcel, classLoader);
            case 8:
                return new rsc(parcel, classLoader);
            case 9:
                return new bfd(parcel, classLoader);
            case 10:
                return new tfe(parcel, classLoader);
            case 11:
                return new ule(parcel, classLoader);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new lbf(parcel, classLoader);
            default:
                wbf wbfVar = new wbf(parcel, classLoader);
                wbfVar.a = parcel.readInt();
                wbfVar.b = parcel.readInt();
                wbfVar.c = parcel.readParcelable(classLoader);
                return wbfVar;
        }
    }
}
