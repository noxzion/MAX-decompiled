package defpackage;

import java.util.TimeZone;
import ru.ok.android.externcalls.analytics.internal.upload.AbstractUploader;

/* loaded from: classes2.dex */
public final class uye {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;
    public final TimeZone k;

    public uye(String str, String str2, String str3, String str4, String str5) {
        TimeZone timeZone = TimeZone.getDefault();
        this.a = AbstractUploader.SDK_TYPE_STRING;
        this.b = "25.7.2";
        this.c = 6386;
        this.d = null;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = str5;
        this.j = 2;
        this.k = timeZone;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uye)) {
            return false;
        }
        uye uyeVar = (uye) obj;
        return hhd.f(this.a, uyeVar.a) && hhd.f(this.b, uyeVar.b) && this.c == uyeVar.c && hhd.f(this.d, uyeVar.d) && hhd.f(this.e, uyeVar.e) && hhd.f(this.f, uyeVar.f) && hhd.f(this.g, uyeVar.g) && hhd.f(this.h, uyeVar.h) && hhd.f(this.i, uyeVar.i) && this.j == uyeVar.j && hhd.f(this.k, uyeVar.k);
    }

    public final int hashCode() {
        int iD = c3d.d(this.c, me4.d(this.a.hashCode() * 31, 31, this.b), 31);
        String str = this.d;
        return this.k.hashCode() + us8.h(this.j, me4.d(me4.d(me4.d(me4.d(me4.d((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserAgent(deviceType=");
        sb.append(this.a);
        sb.append(", appVersion=");
        sb.append(this.b);
        sb.append(", buildNumber=");
        sb.append(this.c);
        sb.append(", appKey=");
        sb.append(this.d);
        sb.append(", osVersion=");
        sb.append(this.e);
        sb.append(", locale=");
        sb.append(this.f);
        sb.append(", deviceLocale=");
        sb.append(this.g);
        sb.append(", deviceName=");
        sb.append(this.h);
        sb.append(", screen=");
        sb.append(this.i);
        sb.append(", pushDeviceType=");
        int i = this.j;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "RUSTORE" : "GCM" : "HUAWEI");
        sb.append(", timeZone=");
        sb.append(this.k);
        sb.append(")");
        return sb.toString();
    }
}
