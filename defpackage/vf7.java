package defpackage;

import android.media.MediaDescription;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class vf7 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ vf7(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new eg7(parcel);
            case 1:
                return new qk7(parcel);
            case 2:
                return new tk7(parcel);
            case 3:
                return new yk7(parcel.readLong(), (Uri) parcel.readParcelable(yk7.class.getClassLoader()), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, parcel.readInt(), parcel.readInt(), parcel.readLong(), (Uri) parcel.readParcelable(yk7.class.getClassLoader()));
            case 4:
                return new im7(parcel);
            case 5:
                return new lt7(parcel);
            case 6:
                fw7 fw7Var = new fw7(parcel);
                fw7Var.a = ((Integer) parcel.readValue(fw7.class.getClassLoader())).intValue();
                return fw7Var;
            case 7:
                return new ey7(parcel);
            case 8:
                return new fy7(parcel);
            case 9:
                return new i18(parcel);
            case 10:
                c58 c58VarA = c58.a(MediaDescription.CREATOR.createFromParcel(parcel));
                c58VarA.getClass();
                return c58VarA;
            case 11:
                return new a88(parcel);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new sc8(parcel);
            case 13:
                tc8 tc8Var = new tc8();
                tc8Var.a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return tc8Var;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                Parcelable parcelable = parcel.readParcelable(null);
                parcelable.getClass();
                return new uc8(parcelable, null);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new xh8(parcel.readInt(), (mge) parcel.readParcelable(xh8.class.getClassLoader()), d7d.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), (b7d) parcel.readParcelable(xh8.class.getClassLoader()));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new aj8(parcel.readLong(), ch2.valueOf(parcel.readString()), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            case LangUtils.HASH_SEED /* 17 */:
                return new wo8(parcel);
            case 18:
                return new vq8(parcel);
            case 19:
                return new nr8(parcel);
            case 20:
                return new y29(parcel);
            case 21:
                return new a39(parcel);
            case 22:
                return new t59(parcel);
            case 23:
                return new u59(parcel);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return e69.a(parcel.readInt(), parcel.readInt());
            case 25:
                return new o69(parcel);
            case 26:
                return new p69(parcel);
            case 27:
                return new u79(parcel);
            case 28:
                return new v79(parcel);
            default:
                return new ne9(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new eg7[i];
            case 1:
                return new qk7[i];
            case 2:
                return new tk7[i];
            case 3:
                return new yk7[i];
            case 4:
                return new im7[i];
            case 5:
                return new lt7[i];
            case 6:
                return new fw7[i];
            case 7:
                return new ey7[i];
            case 8:
                return new fy7[i];
            case 9:
                return new i18[i];
            case 10:
                return new c58[i];
            case 11:
                return new a88[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new sc8[i];
            case 13:
                return new tc8[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new uc8[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new xh8[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new aj8[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new wo8[i];
            case 18:
                return new vq8[i];
            case 19:
                return new nr8[i];
            case 20:
                return new y29[i];
            case 21:
                return new a39[i];
            case 22:
                return new t59[i];
            case 23:
                return new u59[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new e69[i];
            case 25:
                return new o69[i];
            case 26:
                return new p69[i];
            case 27:
                return new u79[i];
            case 28:
                return new v79[i];
            default:
                return new ne9[i];
        }
    }
}
