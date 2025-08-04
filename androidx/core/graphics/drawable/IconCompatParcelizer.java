package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.g1f;
import defpackage.h1f;
import java.nio.charset.Charset;
import org.apache.http.protocol.HTTP;

/* loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(g1f g1fVar) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = g1fVar.f(iconCompat.a, 1);
        byte[] bArr = iconCompat.c;
        if (g1fVar.e(2)) {
            Parcel parcel = ((h1f) g1fVar).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = g1fVar.g(iconCompat.d, 3);
        iconCompat.e = g1fVar.f(iconCompat.e, 4);
        iconCompat.f = g1fVar.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) g1fVar.g(iconCompat.g, 6);
        String string = iconCompat.i;
        if (g1fVar.e(7)) {
            string = ((h1f) g1fVar).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (g1fVar.e(8)) {
            string2 = ((h1f) g1fVar).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                } else {
                    byte[] bArr3 = iconCompat.c;
                    iconCompat.b = bArr3;
                    iconCompat.a = 3;
                    iconCompat.e = 0;
                    iconCompat.f = bArr3.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName(HTTP.UTF_16));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, g1f g1fVar) {
        g1fVar.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName(HTTP.UTF_16));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName(HTTP.UTF_16));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            g1fVar.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            g1fVar.i(2);
            int length = bArr.length;
            Parcel parcel = ((h1f) g1fVar).e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            g1fVar.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            g1fVar.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            g1fVar.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            g1fVar.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            g1fVar.i(7);
            ((h1f) g1fVar).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            g1fVar.i(8);
            ((h1f) g1fVar).e.writeString(str2);
        }
    }
}
