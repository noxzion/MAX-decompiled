package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class ofe extends yo6 {
    public static final Parcelable.Creator<ofe> CREATOR = new xkd(15);
    public final String b;
    public final ws6 c;

    public ofe(String str, String str2, e8c e8cVar) {
        super(str);
        oyb.d(!e8cVar.isEmpty());
        this.b = str2;
        ws6 ws6VarJ = ws6.j(e8cVar);
        this.c = ws6VarJ;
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
        if (obj == null || ofe.class != obj.getClass()) {
            return false;
        }
        ofe ofeVar = (ofe) obj;
        return oze.a(this.a, ofeVar.a) && oze.a(this.b, ofeVar.b) && this.c.equals(ofeVar.c);
    }

    public final int hashCode() {
        int iD = me4.d(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iD + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.yo6
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.x29
    public final void w(x78 x78Var) throws NumberFormatException {
        String str = this.a;
        str.getClass();
        ws6 ws6Var = this.c;
        char c = 65535;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 21;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 22;
                    break;
                }
                break;
        }
        try {
            switch (c) {
                case 0:
                case '\n':
                    x78Var.d((CharSequence) ws6Var.get(0));
                    break;
                case 1:
                case 11:
                    x78Var.g((CharSequence) ws6Var.get(0));
                    break;
                case 2:
                case '\r':
                    String str2 = (String) ws6Var.get(0);
                    int i = Integer.parseInt(str2.substring(2, 4));
                    int i2 = Integer.parseInt(str2.substring(0, 2));
                    x78Var.l(Integer.valueOf(i));
                    x78Var.k(Integer.valueOf(i2));
                    break;
                case 3:
                case 18:
                    x78Var.e((CharSequence) ws6Var.get(0));
                    break;
                case 4:
                case 19:
                    x78Var.c((CharSequence) ws6Var.get(0));
                    break;
                case 5:
                case 20:
                    x78Var.h((CharSequence) ws6Var.get(0));
                    break;
                case 6:
                case 21:
                    String[] strArrD0 = oze.d0((String) ws6Var.get(0));
                    int i3 = Integer.parseInt(strArrD0[0]);
                    Integer numValueOf = strArrD0.length > 1 ? Integer.valueOf(Integer.parseInt(strArrD0[1])) : null;
                    x78Var.s(Integer.valueOf(i3));
                    x78Var.r(numValueOf);
                    break;
                case 7:
                case LangUtils.HASH_SEED /* 17 */:
                    x78Var.q((CharSequence) ws6Var.get(0));
                    break;
                case '\b':
                case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                    x78Var.t((CharSequence) ws6Var.get(0));
                    break;
                case '\t':
                case 22:
                    x78Var.m(Integer.valueOf(Integer.parseInt((String) ws6Var.get(0))));
                    break;
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                    Integer numK = xie.K((String) ws6Var.get(0));
                    if (numK != null) {
                        String strA = zo6.a(numK.intValue());
                        if (strA != null) {
                            x78Var.j(strA);
                            break;
                        }
                    } else {
                        x78Var.j((CharSequence) ws6Var.get(0));
                        break;
                    }
                    break;
                case Protos.Attaches.Attach.LOCATION /* 14 */:
                    ArrayList arrayListA = a((String) ws6Var.get(0));
                    int size = arrayListA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                x78Var.k((Integer) arrayListA.get(2));
                            }
                        }
                        x78Var.l((Integer) arrayListA.get(1));
                    }
                    x78Var.m((Integer) arrayListA.get(0));
                    break;
                case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                    ArrayList arrayListA2 = a((String) ws6Var.get(0));
                    int size2 = arrayListA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                x78Var.n((Integer) arrayListA2.get(2));
                            }
                        }
                        x78Var.o((Integer) arrayListA2.get(1));
                    }
                    x78Var.p((Integer) arrayListA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeStringArray((String[]) this.c.toArray(new String[0]));
    }
}
