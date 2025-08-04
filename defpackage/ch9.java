package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ch9 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ ch9(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                dh9 dh9Var = new dh9(parcel);
                dh9Var.a = parcel.readInt();
                return dh9Var;
            case 1:
                return new mi9(parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
            case 2:
                return new ay9(parcel);
            case 3:
                return new v3a(parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString());
            case 4:
                return new oba(parcel.readInt());
            case 5:
                return new pba(oba.CREATOR.createFromParcel(parcel).a, parcel.readInt(), parcel.readInt(), 0);
            case 6:
                zba zbaVar = (zba) parcel.readParcelable(fca.class.getClassLoader());
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                return new fca(zbaVar, (CharSequence) creator.createFromParcel(parcel), (CharSequence) creator.createFromParcel(parcel), (eca) parcel.readParcelable(fca.class.getClassLoader()), pba.CREATOR.createFromParcel(parcel), (tba) parcel.readParcelable(fca.class.getClassLoader()));
            case 7:
                parcel.readInt();
                return qba.b;
            case 8:
                parcel.readInt();
                return rba.b;
            case 9:
                parcel.readInt();
                return sba.b;
            case 10:
                return new uba(parcel.readInt(), parcel.readInt());
            case 11:
                return new vba(parcel.readInt());
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                parcel.readInt();
                return wba.a;
            case 13:
                return new xba(parcel.readInt());
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                parcel.readInt();
                return yba.a;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                parcel.readInt();
                return aca.a;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                parcel.readInt();
                return bca.a;
            case LangUtils.HASH_SEED /* 17 */:
                parcel.readInt();
                return cca.a;
            case 18:
                return new dca((mge) parcel.readParcelable(dca.class.getClassLoader()));
            case 19:
                return new ParcelImpl(parcel);
            case 20:
                return new gja(parcel);
            case 21:
                return new hma(parcel.readString(), parcel.createStringArray(), parcel.readInt());
            case 22:
                return new kpa((Uri) parcel.readParcelable(Uri.class.getClassLoader()), (Uri) parcel.readParcelable(Uri.class.getClassLoader()), (jw3) parcel.readParcelable(jw3.class.getClassLoader()), (js4) parcel.readParcelable(js4.class.getClassLoader()), (Uri) parcel.readParcelable(Uri.class.getClassLoader()), (Uri) parcel.readParcelable(Uri.class.getClassLoader()));
            case 23:
                return new npa(parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new nua(parcel);
            case 25:
                return new oua(parcel);
            case 26:
                return new cya(parcel);
            case 27:
                return new bya(parcel);
            case 28:
                return new r2b(parcel);
            default:
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(Integer.valueOf(parcel.readInt()), parcel.readString());
                }
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(mi9.CREATOR.createFromParcel(parcel));
                }
                return new y2b(linkedHashMap, arrayList, parcel.readInt() == 0 ? null : mi9.CREATOR.createFromParcel(parcel));
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new dh9[i];
            case 1:
                return new mi9[i];
            case 2:
                return new ay9[i];
            case 3:
                return new v3a[i];
            case 4:
                return new oba[i];
            case 5:
                return new pba[i];
            case 6:
                return new fca[i];
            case 7:
                return new qba[i];
            case 8:
                return new rba[i];
            case 9:
                return new sba[i];
            case 10:
                return new uba[i];
            case 11:
                return new vba[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new wba[i];
            case 13:
                return new xba[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new yba[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new aca[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new bca[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new cca[i];
            case 18:
                return new dca[i];
            case 19:
                return new ParcelImpl[i];
            case 20:
                return new gja[i];
            case 21:
                return new hma[i];
            case 22:
                return new kpa[i];
            case 23:
                return new npa[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new nua[i];
            case 25:
                return new oua[i];
            case 26:
                return new cya[i];
            case 27:
                return new bya[i];
            case 28:
                return new r2b[i];
            default:
                return new y2b[i];
        }
    }
}
