package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class p5g extends vyf {
    public final un6 I0(ks9 ks9Var, String str, int i) {
        Parcel parcelG0 = G0();
        e2g.c(parcelG0, ks9Var);
        parcelG0.writeString(str);
        parcelG0.writeInt(i);
        Parcel parcelK = k(parcelG0, 2);
        un6 un6VarK0 = ks9.K0(parcelK.readStrongBinder());
        parcelK.recycle();
        return un6VarK0;
    }

    public final un6 J0(ks9 ks9Var, String str, int i, ks9 ks9Var2) {
        Parcel parcelG0 = G0();
        e2g.c(parcelG0, ks9Var);
        parcelG0.writeString(str);
        parcelG0.writeInt(i);
        e2g.c(parcelG0, ks9Var2);
        Parcel parcelK = k(parcelG0, 8);
        un6 un6VarK0 = ks9.K0(parcelK.readStrongBinder());
        parcelK.recycle();
        return un6VarK0;
    }

    public final un6 K0(ks9 ks9Var, String str, int i) {
        Parcel parcelG0 = G0();
        e2g.c(parcelG0, ks9Var);
        parcelG0.writeString(str);
        parcelG0.writeInt(i);
        Parcel parcelK = k(parcelG0, 4);
        un6 un6VarK0 = ks9.K0(parcelK.readStrongBinder());
        parcelK.recycle();
        return un6VarK0;
    }

    public final un6 L0(ks9 ks9Var, String str, boolean z, long j) {
        Parcel parcelG0 = G0();
        e2g.c(parcelG0, ks9Var);
        parcelG0.writeString(str);
        parcelG0.writeInt(z ? 1 : 0);
        parcelG0.writeLong(j);
        Parcel parcelK = k(parcelG0, 7);
        un6 un6VarK0 = ks9.K0(parcelK.readStrongBinder());
        parcelK.recycle();
        return un6VarK0;
    }
}
