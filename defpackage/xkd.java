package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class xkd implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ xkd(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new ykd(parcel);
            case 1:
                return new zkd(parcel);
            case 2:
                return new umd(parcel);
            case 3:
                return new vmd(parcel);
            case 4:
                return new wmd();
            case 5:
                return new xmd();
            case 6:
                return new cnd(parcel);
            case 7:
                return new dnd(parcel);
            case 8:
                jod jodVar = new jod();
                jodVar.a = parcel.readInt();
                jodVar.b = parcel.readInt();
                jodVar.o = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    jodVar.c = iArr;
                    parcel.readIntArray(iArr);
                }
                return jodVar;
            case 9:
                kod kodVar = new kod();
                kodVar.a = parcel.readInt();
                kodVar.b = parcel.readInt();
                int i2 = parcel.readInt();
                kodVar.c = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    kodVar.o = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i3 = parcel.readInt();
                kodVar.X = i3;
                if (i3 > 0) {
                    int[] iArr3 = new int[i3];
                    kodVar.Y = iArr3;
                    parcel.readIntArray(iArr3);
                }
                kodVar.w0 = parcel.readInt() == 1;
                kodVar.x0 = parcel.readInt() == 1;
                kodVar.y0 = parcel.readInt() == 1;
                kodVar.Z = parcel.readArrayList(jod.class.getClassLoader());
                return kodVar;
            case 10:
                return kpd.valueOf(parcel.readString());
            case 11:
                return new hzd(parcel);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new izd(parcel);
            case 13:
                SparseArray sparseArray = new SparseArray();
                int i4 = parcel.readInt();
                for (int i5 = 0; i5 < i4; i5++) {
                    sparseArray.put(parcel.readInt(), parcel.readString());
                }
                return new e0e(sparseArray);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new nfe(parcel);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                String string = parcel.readString();
                string.getClass();
                String string2 = parcel.readString();
                String[] strArrCreateStringArray = parcel.createStringArray();
                strArrCreateStringArray.getClass();
                return new ofe(string, string2, ws6.k(strArrCreateStringArray));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new zie(parcel.readInt());
            case LangUtils.HASH_SEED /* 17 */:
                return new gje(parcel.readLong(), parcel.readLong());
            case 18:
                return new hje(parcel.readLong(), parcel.readLong());
            case 19:
                return new poe(parcel);
            case 20:
                return new ooe(parcel);
            case 21:
                return new iye(parcel);
            case 22:
                return new jye(parcel);
            case 23:
                parcel.readInt();
                return p2f.a;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new q2f(n2f.valueOf(parcel.readString()));
            case 25:
                parcel.readInt();
                return u7f.a;
            case 26:
                return new v7f(qjb.valueOf(parcel.readString()));
            case 27:
                return new vdf(parcel);
            case 28:
                return new wdf(parcel);
            default:
                return new xdf(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new ykd[i];
            case 1:
                return new zkd[i];
            case 2:
                return new umd[i];
            case 3:
                return new vmd[i];
            case 4:
                return new wmd[i];
            case 5:
                return new xmd[i];
            case 6:
                return new cnd[i];
            case 7:
                return new dnd[i];
            case 8:
                return new jod[i];
            case 9:
                return new kod[i];
            case 10:
                return new kpd[i];
            case 11:
                return new hzd[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new izd[i];
            case 13:
                return new e0e[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new nfe[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new ofe[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new zie[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new gje[i];
            case 18:
                return new hje[i];
            case 19:
                return new poe[i];
            case 20:
                return new ooe[i];
            case 21:
                return new iye[i];
            case 22:
                return new jye[i];
            case 23:
                return new p2f[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new q2f[i];
            case 25:
                return new u7f[i];
            case 26:
                return new v7f[i];
            case 27:
                return new vdf[i];
            case 28:
                return new wdf[i];
            default:
                return new xdf[i];
        }
    }
}
