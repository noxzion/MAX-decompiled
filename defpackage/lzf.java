package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class lzf extends bzf implements yzf {
    @Override // defpackage.bzf
    public final boolean G0(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 3:
                kzf.b(parcel);
                break;
            case 4:
                kzf.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                kzf.b(parcel);
                break;
            case 7:
                kzf.b(parcel);
                break;
            case 8:
                k0g k0gVar = (k0g) kzf.a(parcel, k0g.CREATOR);
                kzf.b(parcel);
                rzf rzfVar = (rzf) this;
                rzfVar.e.post(new q36((Object) rzfVar, (Object) k0gVar, false, 28));
                break;
            case 9:
                kzf.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
