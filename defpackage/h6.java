package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Locale;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class h6 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ h6(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new i6(parcel);
            case 1:
                return new h8(parcel);
            case 2:
                return new aa(parcel.readInt(), parcel.readInt(), parcel.readString());
            case 3:
                return new tl(parcel);
            case 4:
                return new ul(parcel);
            case 5:
                ao aoVar = new ao(parcel);
                aoVar.a = parcel.readByte() != 0;
                return aoVar;
            case 6:
                String string = parcel.readString();
                string.getClass();
                return new vo(parcel.readInt(), string);
            case 7:
                String string2 = parcel.readString();
                string2.getClass();
                return new wo(parcel.readInt(), string2);
            case 8:
                return new id0(parcel);
            case 9:
                return new jd0(parcel);
            case 10:
                xe0 xe0Var = new xe0();
                xe0Var.x0 = 255;
                xe0Var.z0 = -2;
                xe0Var.A0 = -2;
                xe0Var.B0 = -2;
                xe0Var.I0 = Boolean.TRUE;
                xe0Var.a = parcel.readInt();
                xe0Var.b = (Integer) parcel.readSerializable();
                xe0Var.c = (Integer) parcel.readSerializable();
                xe0Var.o = (Integer) parcel.readSerializable();
                xe0Var.X = (Integer) parcel.readSerializable();
                xe0Var.Y = (Integer) parcel.readSerializable();
                xe0Var.Z = (Integer) parcel.readSerializable();
                xe0Var.w0 = (Integer) parcel.readSerializable();
                xe0Var.x0 = parcel.readInt();
                xe0Var.y0 = parcel.readString();
                xe0Var.z0 = parcel.readInt();
                xe0Var.A0 = parcel.readInt();
                xe0Var.B0 = parcel.readInt();
                xe0Var.D0 = parcel.readString();
                xe0Var.E0 = parcel.readString();
                xe0Var.F0 = parcel.readInt();
                xe0Var.H0 = (Integer) parcel.readSerializable();
                xe0Var.J0 = (Integer) parcel.readSerializable();
                xe0Var.K0 = (Integer) parcel.readSerializable();
                xe0Var.L0 = (Integer) parcel.readSerializable();
                xe0Var.M0 = (Integer) parcel.readSerializable();
                xe0Var.N0 = (Integer) parcel.readSerializable();
                xe0Var.O0 = (Integer) parcel.readSerializable();
                xe0Var.R0 = (Integer) parcel.readSerializable();
                xe0Var.P0 = (Integer) parcel.readSerializable();
                xe0Var.Q0 = (Integer) parcel.readSerializable();
                xe0Var.I0 = (Boolean) parcel.readSerializable();
                xe0Var.C0 = (Locale) parcel.readSerializable();
                xe0Var.S0 = (Boolean) parcel.readSerializable();
                return xe0Var;
            case 11:
                wi0 wi0Var = new wi0(parcel);
                wi0Var.a = parcel.readFloat();
                wi0Var.b = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                wi0Var.c = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                wi0Var.o = parcel.readFloat();
                wi0Var.X = parcel.createBooleanArray()[0];
                return wi0Var;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new bl0(parcel);
            case 13:
                return new cl0(parcel);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new kw0((e69) parcel.readParcelable(e69.class.getClassLoader()), (e69) parcel.readParcelable(e69.class.getClassLoader()), (t04) parcel.readParcelable(t04.class.getClassLoader()), (e69) parcel.readParcelable(e69.class.getClassLoader()), parcel.readInt());
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new le1(parcel.readLong(), parcel.readInt());
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new vz1((tk7) parcel.readParcelable(vz1.class.getClassLoader()), (Uri) parcel.readParcelable(vz1.class.getClassLoader()));
            case LangUtils.HASH_SEED /* 17 */:
                return new wz1((tk7) parcel.readParcelable(wz1.class.getClassLoader()), (Uri) parcel.readParcelable(wz1.class.getClassLoader()));
            case 18:
                return new xz1((tk7) parcel.readParcelable(xz1.class.getClassLoader()), parcel.readString());
            case 19:
                return new p12(parcel);
            case 20:
                return new q12(parcel);
            case 21:
                return new r12(parcel);
            case 22:
                return new s12(parcel);
            case 23:
                return s62.valueOf(parcel.readString());
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return ie2.valueOf(parcel.readString());
            case 25:
                return mi2.valueOf(parcel.readString());
            case 26:
                return ti2.valueOf(parcel.readString());
            case 27:
                return new j13(parcel.readInt());
            case 28:
                return new v33(parcel);
            default:
                return new x33(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new i6[i];
            case 1:
                return new h8[i];
            case 2:
                return new aa[i];
            case 3:
                return new tl[i];
            case 4:
                return new ul[i];
            case 5:
                return new ao[i];
            case 6:
                return new vo[i];
            case 7:
                return new wo[i];
            case 8:
                return new id0[i];
            case 9:
                return new jd0[i];
            case 10:
                return new xe0[i];
            case 11:
                return new wi0[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new bl0[i];
            case 13:
                return new cl0[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new kw0[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new le1[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new vz1[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new wz1[i];
            case 18:
                return new xz1[i];
            case 19:
                return new p12[i];
            case 20:
                return new q12[i];
            case 21:
                return new r12[i];
            case 22:
                return new s12[i];
            case 23:
                return new s62[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new ie2[i];
            case 25:
                return new mi2[i];
            case 26:
                return new ti2[i];
            case 27:
                return new j13[i];
            case 28:
                return new v33[i];
            default:
                return new x33[i];
        }
    }
}
