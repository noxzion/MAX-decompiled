package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class kpd implements Parcelable, jt0 {
    public static final Parcelable.Creator<kpd> CREATOR;
    public static final /* synthetic */ kpd[] X;
    public static final /* synthetic */ pz4 Y;
    public static final m54 b;
    public static final kpd c;
    public static final kpd o;
    public final String a;

    static {
        kpd kpdVar = new kpd("CHAT", 0, "chat");
        c = kpdVar;
        kpd kpdVar2 = new kpd("CHANNEL", 1, "channel");
        o = kpdVar2;
        kpd[] kpdVarArr = {kpdVar, kpdVar2};
        X = kpdVarArr;
        Y = new pz4(kpdVarArr);
        b = new m54();
        CREATOR = new xkd(10);
    }

    public kpd(String str, int i, String str2) {
        this.a = str2;
    }

    public static kpd valueOf(String str) {
        return (kpd) Enum.valueOf(kpd.class, str);
    }

    public static kpd[] values() {
        return (kpd[]) X.clone();
    }

    @Override // defpackage.jt0
    public final Object a(String str) {
        kpd kpdVar;
        b.getClass();
        Iterator it = Y.iterator();
        do {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            kpdVar = (kpd) u1Var.next();
        } while (!hhd.f(kpdVar.a, str));
        return kpdVar;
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
