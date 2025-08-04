package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import java.util.ArrayList;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class w33 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ w33(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i;
        switch (this.a) {
            case 0:
                return new y33(parcel);
            case 1:
                int i2 = parcel.readInt();
                mge mgeVar = (mge) parcel.readParcelable(kc3.class.getClassLoader());
                String string = parcel.readString();
                if (string == null) {
                    throw new NullPointerException("Name is null");
                }
                if (string.equals("NEGATIVE")) {
                    i = 1;
                } else if (string.equals("NEUTRAL")) {
                    i = 2;
                } else if (string.equals("PRIMARY")) {
                    i = 3;
                } else {
                    if (!string.equals("THEMED")) {
                        throw new IllegalArgumentException("No enum constant one.me.sdk.bottomsheet.ConfirmationBottomSheet.Button.Type.".concat(string));
                    }
                    i = 4;
                }
                return new kc3(i2, mgeVar, i, parcel.readInt() != 0);
            case 2:
                return new yj3(parcel);
            case 3:
                return new pm3(parcel);
            case 4:
                return new jw3(parcel);
            case 5:
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(Long.valueOf(parcel.readLong()));
                }
                int i5 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    arrayList2.add(parcel.readBundle(kx3.class.getClassLoader()));
                }
                int i7 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList3.add(Long.valueOf(parcel.readLong()));
                }
                return new kx3(arrayList, arrayList2, arrayList3, parcel.readInt());
            case 6:
                v04 v04VarCreateFromParcel = v04.CREATOR.createFromParcel(parcel);
                Parcelable.Creator<zie> creator = zie.CREATOR;
                return new k04(v04VarCreateFromParcel, creator.createFromParcel(parcel), creator.createFromParcel(parcel));
            case 7:
                return new t04(parcel.readLong());
            case 8:
                return new v04(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString());
            case 9:
                return new k34((Uri) parcel.readParcelable(k34.class.getClassLoader()));
            case 10:
                return new pl4(parcel);
            case 11:
                return new sn4(parcel);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new wn4(parcel);
            case 13:
                return new xn4(parcel);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new un4(parcel);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new vn4(parcel);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new js4(parcel);
            case LangUtils.HASH_SEED /* 17 */:
                return new v05(parcel);
            case 18:
                return new w05(parcel);
            case 19:
                return new ei5(parcel);
            case 20:
                ej5 ej5Var = new ej5(-2, -2);
                ej5Var.X = 0.0f;
                ej5Var.Y = 1.0f;
                ej5Var.Z = -1;
                ej5Var.w0 = -1.0f;
                ej5Var.z0 = 16777215;
                ej5Var.A0 = 16777215;
                ej5Var.X = parcel.readFloat();
                ej5Var.Y = parcel.readFloat();
                ej5Var.Z = parcel.readInt();
                ej5Var.w0 = parcel.readFloat();
                ej5Var.x0 = parcel.readInt();
                ej5Var.y0 = parcel.readInt();
                ej5Var.z0 = parcel.readInt();
                ej5Var.A0 = parcel.readInt();
                ej5Var.B0 = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) ej5Var).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ej5Var).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ej5Var).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ej5Var).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ej5Var).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) ej5Var).width = parcel.readInt();
                return ej5Var;
            case 21:
                fj5 fj5Var = new fj5();
                fj5Var.a = parcel.readInt();
                fj5Var.b = parcel.readInt();
                return fj5Var;
            case 22:
                qx5 qx5Var = new qx5();
                qx5Var.a = parcel.readString();
                qx5Var.b = parcel.readInt();
                return qx5Var;
            case 23:
                return new wx5(parcel);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new zx5(parcel);
            case 25:
                return new d46(parcel.readInt());
            case 26:
                return new e46(parcel.readString());
            case 27:
                boolean z = parcel.readInt() != 0;
                boolean z2 = parcel.readInt() != 0;
                boolean z3 = parcel.readInt() != 0;
                boolean z4 = parcel.readInt() != 0;
                int i9 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i9);
                for (int i10 = 0; i10 != i9; i10++) {
                    arrayList4.add(parcel.readParcelable(q46.class.getClassLoader()));
                }
                return new q46(z, z2, z3, z4, arrayList4, parcel.readInt() != 0, parcel.readInt() != 0);
            case 28:
                return new d76(parcel);
            default:
                return new e76(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new y33[i];
            case 1:
                return new kc3[i];
            case 2:
                return new yj3[i];
            case 3:
                return new pm3[i];
            case 4:
                return new jw3[i];
            case 5:
                return new kx3[i];
            case 6:
                return new k04[i];
            case 7:
                return new t04[i];
            case 8:
                return new v04[i];
            case 9:
                return new k34[i];
            case 10:
                return new pl4[i];
            case 11:
                return new sn4[i];
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new wn4[i];
            case 13:
                return new xn4[i];
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new un4[i];
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new vn4[i];
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new js4[i];
            case LangUtils.HASH_SEED /* 17 */:
                return new v05[i];
            case 18:
                return new w05[i];
            case 19:
                return new ei5[i];
            case 20:
                return new ej5[i];
            case 21:
                return new fj5[i];
            case 22:
                return new qx5[i];
            case 23:
                return new wx5[i];
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new zx5[i];
            case 25:
                return new d46[i];
            case 26:
                return new e46[i];
            case 27:
                return new q46[i];
            case 28:
                return new d76[i];
            default:
                return new e76[i];
        }
    }
}
