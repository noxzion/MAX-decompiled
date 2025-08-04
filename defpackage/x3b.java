package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import java.util.ArrayList;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class x3b implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ x3b(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i;
        switch (this.a) {
            case 0:
                return new y3b(parcel);
            case 1:
                return new z3b(parcel);
            case 2:
                return new b4b(parcel);
            case 3:
                return new c4b(parcel);
            case 4:
                return r6b.valueOf(parcel.readString());
            case 5:
                return b7b.valueOf(parcel.readString());
            case 6:
                return c8b.valueOf(parcel.readString());
            case 7:
                return d8b.valueOf(parcel.readString());
            case 8:
                return new ejb(parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readLong(), parcel.readString(), parcel.readLong(), ti2.CREATOR.createFromParcel(parcel));
            case 9:
                return new ujb(new rjb(qjb.values()[parcel.readInt()], parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), Byte.valueOf(parcel.readByte()).equals(1)));
            case 10:
                return new dyb(parcel.readInt(), parcel.readFloat());
            case 11:
                return new z7c(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int iE0 = iu7.e0(parcel);
                Bundle bundleJ = null;
                while (parcel.dataPosition() < iE0) {
                    int i2 = parcel.readInt();
                    if (((char) i2) != 2) {
                        iu7.Y(parcel, i2);
                    } else {
                        bundleJ = iu7.j(parcel, i2);
                    }
                }
                iu7.r(parcel, iE0);
                return new v8c(bundleJ);
            case 13:
                return new yac(parcel.readInt());
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(Long.valueOf(parcel.readLong()));
                }
                int i5 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(parcel.readBundle(ugc.class.getClassLoader()));
                }
                int i7 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList3.add(Long.valueOf(parcel.readLong()));
                }
                return new ugc(arrayList, arrayList2, arrayList3, parcel.readInt());
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new zlc(parcel.readParcelable(zlc.class.getClassLoader()));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new amc(k04.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, parcel.readParcelable(amc.class.getClassLoader()));
            case LangUtils.HASH_SEED /* 17 */:
                return new inc(parcel.readString());
            case 18:
                return new trc((ForegroundColorSpan) parcel.readParcelable(trc.class.getClassLoader()), (BackgroundColorSpan) parcel.readParcelable(trc.class.getClassLoader()));
            case 19:
                return new qwc(yk7.CREATOR.createFromParcel(parcel), parcel.readInt() != 0, (Uri) parcel.readParcelable(qwc.class.getClassLoader()), (Uri) parcel.readParcelable(qwc.class.getClassLoader()), parcel.readString(), (RectF) parcel.readParcelable(qwc.class.getClassLoader()), (Rect) parcel.readParcelable(qwc.class.getClassLoader()), (Uri) parcel.readParcelable(qwc.class.getClassLoader()));
            case 20:
                int i9 = parcel.readInt();
                mge mgeVar = (mge) parcel.readParcelable(a6d.class.getClassLoader());
                String string = parcel.readString();
                if (string == null) {
                    throw new NullPointerException("Name is null");
                }
                if (string.equals("LINK")) {
                    i = 1;
                } else {
                    if (!string.equals("NEUTRAL")) {
                        throw new IllegalArgumentException("No enum constant one.me.settings.SettingsAvatarBottomSheet.Button.Type.".concat(string));
                    }
                    i = 2;
                }
                return new a6d(i9, i, mgeVar);
            case 21:
                parcel.readInt();
                return w6d.a;
            case 22:
                return new x6d((mge) parcel.readParcelable(x6d.class.getClassLoader()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
            case 23:
                return new y6d(parcel.readInt() != 0, parcel.readInt() != 0);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new z6d(parcel.readInt() != 0, parcel.readInt() != 0);
            case 25:
                return new a7d((mge) parcel.readParcelable(a7d.class.getClassLoader()));
            case 26:
                ArrayList arrayList4 = new ArrayList();
                parcel.readList(arrayList4, zjd.class.getClassLoader());
                return new bkd(arrayList4);
            case 27:
                ArrayList arrayList5 = new ArrayList();
                parcel.readList(arrayList5, akd.class.getClassLoader());
                return new ckd(arrayList5);
            case 28:
                return new zjd(parcel.readLong(), parcel.readLong(), parcel.readInt());
            default:
                return new akd(parcel.readLong(), parcel.readLong(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new y3b[i];
            case 1:
                return new z3b[i];
            case 2:
                return new b4b[i];
            case 3:
                return new c4b[i];
            case 4:
                return new r6b[i];
            case 5:
                return new b7b[i];
            case 6:
                return new c8b[i];
            case 7:
                return new d8b[i];
            case 8:
                return new ejb[i];
            case 9:
                return new ujb[i];
            case 10:
                return new dyb[i];
            case 11:
                return new z7c[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new v8c[i];
            case 13:
                return new yac[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new ugc[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new zlc[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new amc[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new inc[i];
            case 18:
                return new trc[i];
            case 19:
                return new qwc[i];
            case 20:
                return new a6d[i];
            case 21:
                return new w6d[i];
            case 22:
                return new x6d[i];
            case 23:
                return new y6d[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new z6d[i];
            case 25:
                return new a7d[i];
            case 26:
                return new bkd[i];
            case 27:
                return new ckd[i];
            case 28:
                return new zjd[i];
            default:
                return new akd[i];
        }
    }
}
