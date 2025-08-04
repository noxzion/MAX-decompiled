package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class r6b implements Parcelable, jt0 {
    public static final Parcelable.Creator<r6b> CREATOR;
    public static final r6b X;
    public static final /* synthetic */ r6b[] Y;
    public static final /* synthetic */ pz4 Z;
    public static final y76 b;
    public static final r6b c;
    public static final r6b o;
    public final String a;

    static {
        r6b r6bVar = new r6b("LOCAL_CHAT", 0, "local_chat");
        c = r6bVar;
        r6b r6bVar2 = new r6b("SERVER_CHAT", 1, "server_chat");
        o = r6bVar2;
        r6b r6bVar3 = new r6b("CONTACT", 2, "contact");
        X = r6bVar3;
        r6b[] r6bVarArr = {r6bVar, r6bVar2, r6bVar3};
        Y = r6bVarArr;
        Z = new pz4(r6bVarArr);
        b = new y76(15);
        CREATOR = new x3b(4);
    }

    public r6b(String str, int i, String str2) {
        this.a = str2;
    }

    public static r6b valueOf(String str) {
        return (r6b) Enum.valueOf(r6b.class, str);
    }

    public static r6b[] values() {
        return (r6b[]) Y.clone();
    }

    @Override // defpackage.jt0
    public final Object a(String str) {
        b.getClass();
        return y76.p(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
