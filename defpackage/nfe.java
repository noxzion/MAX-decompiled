package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class nfe extends xo6 {
    public static final Parcelable.Creator<nfe> CREATOR = new xkd(14);
    public final String b;
    public final String c;

    public nfe(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nfe.class != obj.getClass()) {
            return false;
        }
        nfe nfeVar = (nfe) obj;
        return mze.a(this.a, nfeVar.a) && mze.a(this.b, nfeVar.b) && mze.a(this.c, nfeVar.c);
    }

    public final int hashCode() {
        int iD = me4.d(527, 31, this.a);
        String str = this.b;
        int iHashCode = (iD + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    @Override // defpackage.w29
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(defpackage.w78 r9) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nfe.p(w78):void");
    }

    @Override // defpackage.xo6
    public final String toString() {
        String str = this.a;
        int iE = me4.e(22, str);
        String str2 = this.b;
        int iE2 = me4.e(iE, str2);
        String str3 = this.c;
        StringBuilder sb = new StringBuilder(me4.e(iE2, str3));
        sb.append(str);
        sb.append(": description=");
        sb.append(str2);
        sb.append(": value=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public nfe(Parcel parcel) {
        String string = parcel.readString();
        int i = mze.a;
        super(string);
        this.b = parcel.readString();
        this.c = parcel.readString();
    }
}
