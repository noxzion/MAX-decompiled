package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class d8b implements Parcelable {
    public static final Parcelable.Creator<d8b> CREATOR;
    public static final /* synthetic */ d8b[] X;
    public static final /* synthetic */ pz4 Y;
    public static final lu7 b;
    public static final d8b c;
    public static final d8b o;
    public final String a;

    static {
        d8b d8bVar = new d8b("LOCAL_CHAT", 0, "local_chat");
        c = d8bVar;
        d8b d8bVar2 = new d8b("SERVER_CHAT", 1, "server_chat");
        d8b d8bVar3 = new d8b("CONTACT", 2, "contact");
        o = d8bVar3;
        d8b[] d8bVarArr = {d8bVar, d8bVar2, d8bVar3};
        X = d8bVarArr;
        Y = new pz4(d8bVarArr);
        b = new lu7();
        CREATOR = new x3b(7);
    }

    public d8b(String str, int i, String str2) {
        this.a = str2;
    }

    public static d8b valueOf(String str) {
        return (d8b) Enum.valueOf(d8b.class, str);
    }

    public static d8b[] values() {
        return (d8b[]) X.clone();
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
