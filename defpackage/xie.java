package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.View;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import org.apache.http.HttpHost;
import org.json.HTTP;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.logout.a;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes.dex */
public abstract class xie {
    public static final x3a a = new x3a(28, "CORE");
    public static final String[] b = {"_id", "lookup"};
    public static final String[] c = {"contact_id", "mimetype", "data2", "data3", "data5", "_id", "data1", "display_name", "photo_uri"};
    public static final /* synthetic */ int d = 0;

    public static wib A(byte[] bArr) {
        ija ijaVar = new ija(bArr);
        if (ijaVar.c < 32) {
            return null;
        }
        ijaVar.G(0);
        int iA = ijaVar.a();
        int iG = ijaVar.g();
        if (iG != iA) {
            ez3.j0("Advertised atom size (" + iG + ") does not match buffer size: " + iA);
            return null;
        }
        int iG2 = ijaVar.g();
        if (iG2 != 1886614376) {
            us8.l(iG2, "Atom type is not pssh: ");
            return null;
        }
        int iT = rx.t(ijaVar.g());
        if (iT > 1) {
            us8.l(iT, "Unsupported pssh version: ");
            return null;
        }
        UUID uuid = new UUID(ijaVar.o(), ijaVar.o());
        if (iT == 1) {
            int iY = ijaVar.y();
            UUID[] uuidArr = new UUID[iY];
            for (int i = 0; i < iY; i++) {
                uuidArr[i] = new UUID(ijaVar.o(), ijaVar.o());
            }
        }
        int iY2 = ijaVar.y();
        int iA2 = ijaVar.a();
        if (iY2 == iA2) {
            byte[] bArr2 = new byte[iY2];
            ijaVar.e(0, bArr2, iY2);
            return new wib(uuid, iT, bArr2);
        }
        ez3.j0("Atom data size (" + iY2 + ") does not match the bytes left: " + iA2);
        return null;
    }

    public static byte[] B(UUID uuid, byte[] bArr) {
        wib wibVarA = A(bArr);
        if (wibVarA == null) {
            return null;
        }
        UUID uuid2 = wibVarA.a;
        if (uuid.equals(uuid2)) {
            return wibVarA.c;
        }
        ez3.j0("UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    public static String C(String str, List list, axb axbVar, xwb xwbVar) {
        String[] strArrSplit = str.split(HTTP.CRLF);
        int i = 0;
        while (true) {
            if (i >= strArrSplit.length) {
                i = -1;
                break;
            }
            if (strArrSplit[i].startsWith("m=audio")) {
                break;
            }
            i++;
        }
        if (i == -1) {
            c(axbVar, xwbVar, "failed to find m=audio line in sdp");
            return str;
        }
        vxf vxfVarA = vxf.a(i, strArrSplit[i]);
        if (vxfVarA == null) {
            c(axbVar, xwbVar, "failed to parse m=audio line");
            return str;
        }
        for (int i2 = i + 1; i2 < strArrSplit.length && !strArrSplit[i2].startsWith("m=audio"); i2++) {
            vxfVarA.e(i2, strArrSplit[i2]);
        }
        if (!vxfVarA.d(list)) {
            c(axbVar, xwbVar, "failed to find any desired codecs");
            return str;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            int i4 = vxfVarA.c;
            if (i3 == i4) {
                vxfVarA.f(sb, list, false);
            } else if (i3 != i4 && !vxfVarA.a.contains(Integer.valueOf(i3))) {
                sb.append(strArrSplit[i3]);
                sb.append(HTTP.CRLF);
            } else if (!z) {
                vxfVarA.c(sb, list, false);
                z = true;
            }
        }
        return sb.toString();
    }

    public static void D(String str, Object obj, StringBuffer stringBuffer, StringBuffer stringBuffer2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (obj == null) {
            return;
        }
        int i = 0;
        if (obj instanceof gr8) {
            int length = stringBuffer.length();
            if (str != null) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(n(str));
                stringBuffer2.append(" <\n");
                stringBuffer.append("  ");
            }
            Class<?> cls = obj.getClass();
            for (Field field : cls.getFields()) {
                int modifiers = field.getModifiers();
                String name = field.getName();
                if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & 8) != 8 && !name.startsWith("_") && !name.endsWith("_")) {
                    Class<?> type = field.getType();
                    Object obj2 = field.get(obj);
                    if (!type.isArray()) {
                        D(name, obj2, stringBuffer, stringBuffer2);
                    } else if (type.getComponentType() == Byte.TYPE) {
                        D(name, obj2, stringBuffer, stringBuffer2);
                    } else {
                        int length2 = obj2 == null ? 0 : Array.getLength(obj2);
                        for (int i2 = 0; i2 < length2; i2++) {
                            D(name, Array.get(obj2, i2), stringBuffer, stringBuffer2);
                        }
                    }
                }
            }
            Method[] methods = cls.getMethods();
            int length3 = methods.length;
            while (i < length3) {
                String name2 = methods[i].getName();
                if (name2.startsWith("set")) {
                    String strSubstring = name2.substring(3);
                    try {
                        if (((Boolean) cls.getMethod("has" + strSubstring, null).invoke(obj, null)).booleanValue()) {
                            D(strSubstring, cls.getMethod("get" + strSubstring, null).invoke(obj, null), stringBuffer, stringBuffer2);
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                }
                i++;
            }
            if (str != null) {
                stringBuffer.setLength(length);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
                return;
            }
            return;
        }
        if (obj instanceof Map) {
            String strN = n(str);
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(strN);
                stringBuffer2.append(" <\n");
                int length4 = stringBuffer.length();
                stringBuffer.append("  ");
                D("key", entry.getKey(), stringBuffer, stringBuffer2);
                D("value", entry.getValue(), stringBuffer, stringBuffer2);
                stringBuffer.setLength(length4);
                stringBuffer2.append(stringBuffer);
                stringBuffer2.append(">\n");
            }
            return;
        }
        String strN2 = n(str);
        stringBuffer2.append(stringBuffer);
        stringBuffer2.append(strN2);
        stringBuffer2.append(": ");
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (!str2.startsWith(HttpHost.DEFAULT_SCHEME_NAME) && str2.length() > 200) {
                str2 = str2.substring(0, 200) + "[...]";
            }
            int length5 = str2.length();
            StringBuilder sb = new StringBuilder(length5);
            while (i < length5) {
                char cCharAt = str2.charAt(i);
                if (cCharAt < ' ' || cCharAt > '~' || cCharAt == '\"' || cCharAt == '\'') {
                    sb.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                } else {
                    sb.append(cCharAt);
                }
                i++;
            }
            String string = sb.toString();
            stringBuffer2.append("\"");
            stringBuffer2.append(string);
            stringBuffer2.append("\"");
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            stringBuffer2.append('\"');
            while (i < bArr.length) {
                int i3 = bArr[i] & 255;
                if (i3 == 92 || i3 == 34) {
                    stringBuffer2.append('\\');
                    stringBuffer2.append((char) i3);
                } else if (i3 < 32 || i3 >= 127) {
                    stringBuffer2.append(String.format("\\%03o", Integer.valueOf(i3)));
                } else {
                    stringBuffer2.append((char) i3);
                }
                i++;
            }
            stringBuffer2.append('\"');
        } else {
            stringBuffer2.append(obj);
        }
        stringBuffer2.append("\n");
    }

    public static long E(ija ijaVar, int i, int i2) {
        ijaVar.G(i);
        if (ijaVar.a() < 5) {
            return -9223372036854775807L;
        }
        int iG = ijaVar.g();
        if ((8388608 & iG) != 0 || ((2096896 & iG) >> 8) != i2 || (iG & 32) == 0 || ijaVar.u() < 7 || ijaVar.a() < 7 || (ijaVar.u() & 16) != 16) {
            return -9223372036854775807L;
        }
        ijaVar.e(0, new byte[6], 6);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }

    public static int F(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static final void G(View view, nc7 nc7Var) {
        view.setTag(drb.view_tree_lifecycle_owner, nc7Var);
    }

    public static int[] H(Collection collection) {
        if (collection instanceof j07) {
            j07 j07Var = (j07) collection;
            return Arrays.copyOfRange(j07Var.a, j07Var.b, j07Var.c);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static final q2d I(gj1 gj1Var) {
        ge1 ge1Var = gj1Var.f;
        Long l = gj1Var.g;
        return new q2d(gj1Var.e, ge1Var, gj1Var.a, l, gj1Var.b, gj1Var.d, gj1Var.c);
    }

    public static final String J(byte b2) {
        return b2 == 1 ? "quotation mark '\"'" : b2 == 2 ? "string escape sequence '\\'" : b2 == 4 ? "comma ','" : b2 == 5 ? "colon ':'" : b2 == 6 ? "start of the object '{'" : b2 == 7 ? "end of the object '}'" : b2 == 8 ? "start of the array '['" : b2 == 9 ? "end of the array ']'" : b2 == 10 ? "end of the input" : b2 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Integer K(java.lang.String r20) {
        /*
            r0 = r20
            r1 = 1
            r20.getClass()
            boolean r2 = r20.isEmpty()
            if (r2 == 0) goto Lf
        Lc:
            r0 = 0
            goto L7d
        Lf:
            r2 = 0
            char r4 = r0.charAt(r2)
            r5 = 45
            if (r4 != r5) goto L19
            r2 = r1
        L19:
            int r4 = r20.length()
            if (r2 != r4) goto L20
            goto Lc
        L20:
            int r4 = r2 + 1
            char r5 = r0.charAt(r2)
            r6 = -1
            r7 = 128(0x80, float:1.8E-43)
            if (r5 >= r7) goto L30
            byte[] r8 = defpackage.wq7.a
            r5 = r8[r5]
            goto L33
        L30:
            byte[] r5 = defpackage.wq7.a
            r5 = r6
        L33:
            if (r5 < 0) goto Lc
            r8 = 10
            if (r5 < r8) goto L3a
            goto Lc
        L3a:
            int r5 = -r5
            long r9 = (long) r5
            long r11 = (long) r8
            r13 = -9223372036854775808
            long r15 = r13 / r11
        L41:
            int r5 = r20.length()
            if (r4 >= r5) goto L6c
            int r5 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 >= r7) goto L54
            byte[] r17 = defpackage.wq7.a
            r4 = r17[r4]
            goto L57
        L54:
            byte[] r4 = defpackage.wq7.a
            r4 = r6
        L57:
            if (r4 < 0) goto Lc
            if (r4 >= r8) goto Lc
            int r17 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r17 >= 0) goto L60
            goto Lc
        L60:
            long r9 = r9 * r11
            long r3 = (long) r4
            long r18 = r3 + r13
            int r18 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r18 >= 0) goto L69
            goto Lc
        L69:
            long r9 = r9 - r3
            r4 = r5
            goto L41
        L6c:
            if (r2 == 0) goto L73
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            goto L7d
        L73:
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 != 0) goto L78
            goto Lc
        L78:
            long r0 = -r9
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L7d:
            if (r0 == 0) goto L96
            long r1 = r0.longValue()
            int r3 = r0.intValue()
            long r3 = (long) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L8d
            goto L96
        L8d:
            int r0 = r0.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            goto L97
        L96:
            r3 = 0
        L97:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xie.K(java.lang.String):java.lang.Integer");
    }

    public static final eue L(Continuation continuation, hu3 hu3Var, Object obj) {
        eue eueVar = null;
        if (!(continuation instanceof qu3)) {
            return null;
        }
        if (hu3Var.get(fue.a) != null) {
            qu3 callerFrame = (qu3) continuation;
            while (true) {
                if ((callerFrame instanceof li4) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof eue) {
                    eueVar = (eue) callerFrame;
                    break;
                }
            }
            if (eueVar != null) {
                eueVar.I(hu3Var, obj);
            }
        }
        return eueVar;
    }

    public static final void M(bve bveVar) {
        kjd.V(bveVar);
        bveVar.e(bp7.class, new n5b(16));
        bveVar.e(iz2.class, new n5b(17));
        bveVar.e(pk.class, new tpc(26));
        bveVar.e(mf6.class, new vpc(4));
        bveVar.e(mtf.class, new vpc(15));
        bveVar.e(jee.class, new vpc(26));
        bveVar.e(gee.class, new wpc(7));
        bveVar.e(und.class, new wpc(18));
        bveVar.e(zz2.class, new wpc(29));
        bveVar.e(aa4.class, new xpc(10));
        bveVar.e(q54.class, new xpc(21));
        bveVar.c(pp7.class, new y7b(11));
        bveVar.e(h3d.class, new h2b(16));
        bveVar.e(kd3.class, new h2b(27));
        bveVar.e(f3d.class, new rpc(8));
        bveVar.e(ad3.class, new rpc(19));
        bveVar.e(dce.class, new spc(0));
        bveVar.e(qbe.class, new spc(11));
        bveVar.e(l2d.class, new spc(22));
        bveVar.e(sce.class, new tpc(3));
        bveVar.e(zs7.class, new tpc(14));
        bveVar.e(tt0.class, new tpc(25));
        bveVar.e(luf.class, new upc(7));
        bveVar.e(cde.class, new upc(18));
        bveVar.e(hz3.class, new upc(26));
        bveVar.e(a04.class, new upc(27));
        bveVar.e(zpc.class, new upc(28));
        bveVar.e(bqc.class, new upc(29));
        bveVar.e(cqc.class, new vpc(0));
        bveVar.e(c9a.class, new vpc(1));
        bveVar.e(bec.class, new n5b(18));
        bveVar.e(OneMeRoomDatabase.class, new n5b(19));
        bveVar.e(xff.class, new y7b(21));
        bveVar.e(in7.class, new vpc(2));
        bveVar.c(pp7.class, new y7b(13));
        bveVar.e(bd.class, new vpc(3));
        bveVar.e(of6.class, new y7b(22));
        bveVar.e(vp9.class, new y7b(23));
        bveVar.e(pva.class, new vpc(5));
        bveVar.e(ldf.class, new vpc(6));
        bveVar.e(tg.class, new vpc(7));
        bveVar.e(ap3.class, new vpc(8));
        bveVar.e(w94.class, new vpc(9));
        bveVar.e(o2b.class, new vpc(10));
        bveVar.c(pp7.class, new y7b(14));
        bveVar.e(q2b.class, new vpc(11));
        bveVar.e(s2b.class, new vpc(12));
        bveVar.e(di3.class, new vpc(13));
        bveVar.e(p1b.class, new vpc(14));
        bveVar.e(n1b.class, new vpc(16));
        bveVar.e(os8.class, new vpc(17));
        bveVar.e(ir8.class, new vpc(18));
        bveVar.e(gn8.class, new n5b(20));
        bveVar.e(go2.class, new vpc(19));
        bveVar.e(rp8.class, new vpc(20));
        bveVar.e(b29.class, new vpc(21));
        bveVar.e(eha.class, new vpc(22));
        bveVar.e(to8.class, new vpc(23));
        bveVar.e(p72.class, new vpc(24));
        bveVar.e(qac.class, new vpc(25));
        bveVar.e(j92.class, new vpc(27));
        bveVar.e(t52.class, new vpc(28));
        bveVar.e(aw2.class, new vpc(29));
        bveVar.e(bv2.class, new wpc(0));
        bveVar.e(qkc.class, new wpc(1));
        bveVar.c(pp7.class, new y7b(15));
        bveVar.e(pj2.class, new n5b(21));
        bveVar.e(kp2.class, new n5b(22));
        bveVar.e(tr2.class, new wpc(2));
        bveVar.e(xy1.class, new wpc(3));
        bveVar.e(vy1.class, new wpc(4));
        bveVar.e(x8c.class, new wpc(5));
        bveVar.e(r59.class, new wpc(6));
        bveVar.c(pp7.class, new y7b(16));
        bveVar.e(yk9.class, new wpc(8));
        bveVar.c(pp7.class, new y7b(17));
        bveVar.e(in3.class, new wpc(9));
        bveVar.e(bf5.class, new wpc(10));
        bveVar.e(zsd.class, new wpc(11));
        bveVar.e(kvd.class, new wpc(12));
        bveVar.e(pud.class, new wpc(13));
        bveVar.e(d0d.class, new wpc(14));
        bveVar.e(pl.class, new wpc(15));
        bveVar.e(v2c.class, new wpc(16));
        bveVar.e(uc5.class, new wpc(17));
        bveVar.e(wo7.class, new wpc(19));
        bveVar.e(lud.class, new wpc(20));
        bveVar.c(pp7.class, new y7b(18));
        bveVar.e(fa5.class, new wpc(21));
        bveVar.e(l95.class, new wpc(22));
        bveVar.c(pp7.class, new y7b(19));
        bveVar.e(xt.class, new wpc(23));
        bveVar.e(v72.class, new wpc(24));
        bveVar.c(pp7.class, new y7b(20));
        bveVar.e(i99.class, new wpc(25));
        bveVar.e(w10.class, new wpc(26));
        bveVar.e(jc5.class, new wpc(27));
        bveVar.e(bkc.class, new wpc(28));
        bveVar.e(wr4.class, new xpc(0));
        bveVar.e(xod.class, new xpc(1));
        bveVar.e(qw9.class, new xpc(2));
        bveVar.e(yae.class, new xpc(3));
        bveVar.e(gy.class, new xpc(4));
        bveVar.e(bs8.class, new xpc(5));
        bveVar.e(m0c.class, new xpc(6));
        bveVar.e(jz2.class, new xpc(7));
        bveVar.e(y8c.class, new xpc(8));
        bveVar.e(n22.class, new xpc(9));
        bveVar.e(zj3.class, new xpc(11));
        bveVar.e(l92.class, new xpc(12));
        bveVar.e(lb1.class, new xpc(13));
        bveVar.e(zs8.class, new xpc(14));
        bveVar.e(n4b.class, new xpc(15));
        bveVar.e(jp7.class, new xpc(16));
        bveVar.e(di7.class, new xpc(17));
        bveVar.e(nee.class, new xpc(18));
        bveVar.e(ydc.class, new xpc(19));
        bveVar.e(oec.class, new xpc(20));
        bveVar.e(nec.class, new h2b(6));
        bveVar.e(xdc.class, new h2b(7));
        bveVar.e(afc.class, new h2b(8));
        bveVar.e(zec.class, new h2b(9));
        bveVar.e(zxe.class, new h2b(10));
        bveVar.e(ft8.class, new h2b(11));
        bveVar.e(om4.class, new h2b(12));
        bveVar.e(l3f.class, new h2b(13));
        bveVar.e(zl3.class, new h2b(14));
        bveVar.e(oa2.class, new h2b(15));
        bveVar.e(nud.class, new h2b(17));
        bveVar.e(p95.class, new h2b(18));
        bveVar.e(a95.class, new h2b(19));
        bveVar.e(n2c.class, new h2b(20));
        bveVar.e(j74.class, new h2b(21));
        bveVar.e(nb1.class, new h2b(22));
        bveVar.e(gj.class, new h2b(23));
        bveVar.e(rj.class, new h2b(24));
        bveVar.e(m07.class, new h2b(25));
        bveVar.e(lce.class, new h2b(26));
        bveVar.e(aa5.class, new h2b(28));
        bveVar.e(w95.class, new h2b(29));
        bveVar.e(ece.class, new rpc(0));
        bveVar.e(hb2.class, new rpc(1));
        bveVar.e(bce.class, new rpc(2));
        bveVar.e(wl9.class, new rpc(3));
        bveVar.e(kq9.class, new rpc(4));
        bveVar.c(pp7.class, new y7b(1));
        bveVar.e(mm9.class, new rpc(5));
        bveVar.e(en9.class, new rpc(6));
        bveVar.e(szc.class, new rpc(7));
        bveVar.e(iv6.class, new rpc(9));
        bveVar.e(nce.class, new rpc(10));
        bveVar.e(sl9.class, new rpc(11));
        bveVar.e(am9.class, new rpc(12));
        bveVar.e(em9.class, new rpc(13));
        bveVar.e(pl9.class, new rpc(14));
        bveVar.e(nl9.class, new rpc(15));
        bveVar.e(om9.class, new rpc(16));
        bveVar.e(ll9.class, new rpc(17));
        bveVar.e(yl9.class, new rpc(18));
        bveVar.e(gl9.class, new rpc(20));
        bveVar.e(vl9.class, new rpc(21));
        bveVar.e(qm9.class, new rpc(22));
        bveVar.e(km9.class, new rpc(23));
        bveVar.e(pc0.class, new rpc(24));
        bveVar.e(m14.class, new rpc(25));
        bveVar.e(zo0.class, new rpc(26));
        bveVar.e(gm4.class, new rpc(27));
        bveVar.e(j3f.class, new rpc(28));
        bveVar.e(i3e.class, new rpc(29));
        bveVar.e(hy.class, new spc(1));
        bveVar.e(gsc.class, new spc(2));
        bveVar.e(voa.class, new spc(3));
        bveVar.e(noa.class, new spc(4));
        bveVar.c(pp7.class, new y7b(2));
        bveVar.e(ph4.class, new spc(5));
        bveVar.e(ck4.class, new spc(6));
        bveVar.e(hjb.class, new spc(7));
        bveVar.c(pp7.class, new y7b(3));
        bveVar.e(dq9.class, new spc(8));
        bveVar.c(pp7.class, new y7b(4));
        bveVar.e(mr9.class, new spc(9));
        bveVar.e(x19.class, new spc(10));
        bveVar.c(pp7.class, new y7b(5));
        bveVar.e(l19.class, new spc(12));
        bveVar.e(ed5.class, new spc(13));
        bveVar.e(u74.class, new spc(14));
        bveVar.e(gd5.class, new spc(15));
        bveVar.e(ywc.class, new spc(16));
        bveVar.e(kn3.class, new spc(17));
        bveVar.e(wf3.class, new spc(18));
        bveVar.e(ch3.class, new spc(19));
        bveVar.e(cn3.class, new spc(20));
        bveVar.e(mn3.class, new spc(21));
        bveVar.e(xf3.class, new spc(23));
        bveVar.e(dn3.class, new spc(24));
        bveVar.e(xp9.class, new spc(25));
        bveVar.c(pp7.class, new y7b(6));
        bveVar.e(na5.class, new spc(26));
        bveVar.c(pp7.class, new y7b(7));
        bveVar.e(eb5.class, new spc(27));
        bveVar.c(pp7.class, new y7b(8));
        bveVar.e(jjb.class, new spc(28));
        bveVar.e(nr9.class, new spc(29));
        bveVar.e(ur9.class, new tpc(0));
        bveVar.c(pp7.class, new y7b(9));
        bveVar.e(fj2.class, new tpc(1));
        bveVar.e(yj7.class, new tpc(2));
        bveVar.e(ab5.class, new tpc(4));
        bveVar.e(tp9.class, new tpc(5));
        bveVar.e(qp9.class, new tpc(6));
        bveVar.e(wae.class, new tpc(7));
        bveVar.e(zf3.class, new tpc(8));
        bveVar.e(dhe.class, new tpc(9));
        bveVar.e(xq6.class, new tpc(10));
        bveVar.e(lu7.class, new tpc(11));
        bveVar.e(l86.class, new tpc(12));
        bveVar.e(s40.class, new tpc(13));
        bveVar.e(xhd.class, new tpc(15));
        bveVar.d(hi7.class, new tpc(16));
        bveVar.d(vs7.class, new tpc(17));
        bveVar.d(ns7.class, new tpc(18));
        bveVar.d(s59.class, new tpc(19));
        bveVar.d(ae5.class, new tpc(20));
        bveVar.d(e74.class, new tpc(21));
        bveVar.b(pp7.class, new y7b(10));
        bveVar.d(dr9.class, new tpc(22));
        bveVar.d(z8c.class, new tpc(23));
        bveVar.d(wd5.class, new tpc(24));
        bveVar.d(hxe.class, new tpc(27));
        bveVar.d(ry.class, new tpc(28));
        bveVar.d(v86.class, new tpc(29));
        bveVar.d(kbd.class, new upc(0));
        bveVar.d(i2c.class, new upc(1));
        bveVar.d(n86.class, new upc(2));
        bveVar.d(sxc.class, new upc(3));
        bveVar.d(rv1.class, new upc(4));
        bveVar.d(oo3.class, new upc(5));
        bveVar.d(rp1.class, new upc(6));
        bveVar.b(pp7.class, new y7b(12));
        bveVar.d(g02.class, new upc(8));
        bveVar.d(zc2.class, new upc(9));
        bveVar.d(th8.class, new upc(10));
        bveVar.d(om3.class, new upc(11));
        bveVar.d(btd.class, new upc(12));
        bveVar.d(gt3.class, new upc(13));
        bveVar.d(sk7.class, new upc(14));
        bveVar.d(g4b.class, new upc(15));
        bveVar.d(i92.class, new upc(16));
        bveVar.d(td7.class, new upc(17));
        bveVar.d(u92.class, new upc(19));
        bveVar.d(p97.class, new upc(20));
        bveVar.d(cr8.class, new n5b(23));
        bveVar.d(ap8.class, new n5b(24));
        bveVar.d(do8.class, new n5b(7));
        bveVar.d(e29.class, new n5b(8));
        bveVar.d(nve.class, new n5b(9));
        bveVar.d(hc5.class, new n5b(10));
        bveVar.d(uo7.class, new upc(21));
        bveVar.d(a.class, new upc(22));
        bveVar.d(xg0.class, new upc(23));
        bveVar.d(rj3.class, new n5b(11));
        bveVar.d(s76.class, new y7b(24));
        bveVar.d(n76.class, new upc(24));
        bveVar.d(zod.class, new n5b(12));
        bveVar.d(g5e.class, new n5b(13));
        bveVar.d(gz.class, new upc(25));
        bveVar.d(oa3.class, new n5b(14));
        bveVar.d(tve.class, new y7b(25));
        bveVar.d(lve.class, new y7b(26));
        bveVar.d(aqc.class, new n5b(15));
    }

    public static final cg3 a(Context context, s16 s16Var) {
        GestureDetector gestureDetector = new GestureDetector(context, new h76(0, s16Var));
        gestureDetector.setIsLongpressEnabled(false);
        return new cg3(gestureDetector, 3);
    }

    public static vxf b(boolean z, String[] strArr, xwb xwbVar) {
        String str = z ? "m=audio " : "m=video ";
        int i = 0;
        while (true) {
            if (i >= strArr.length) {
                i = -1;
                break;
            }
            if (strArr[i].startsWith(str)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            xwbVar.log("CodecPrefUtil", "parseMSection: didn't find section: ".concat(z ? "m=audio" : "m=video"));
            return null;
        }
        vxf vxfVarA = vxf.a(i, strArr[i]);
        if (vxfVarA == null) {
            xwbVar.log("CodecPrefUtil", "parseMSection: failed to parse line: ".concat(z ? "m=audio" : "m=video"));
            return null;
        }
        while (true) {
            i++;
            if (i >= strArr.length || strArr[i].startsWith("m=")) {
                break;
            }
            vxfVarA.e(i, strArr[i]);
        }
        return vxfVarA;
    }

    public static void c(axb axbVar, xwb xwbVar, String str) {
        axbVar.log(tqd.callPreferH264Sdp, "fail", (String) null);
        xwbVar.log("CodecPrefUtil", str);
    }

    public static final void d(rde rdeVar, hee heeVar, String str) {
        kee.i.fine(heeVar.f + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + rdeVar.c);
    }

    public static String e(String str, String str2, String str3, axb axbVar, xwb xwbVar) {
        String str4;
        String str5;
        int i;
        String string;
        String str6;
        v2b v2bVar;
        int iIndexOf;
        String str7;
        String strSubstring;
        String[] strArrSplit = str.split(HTTP.CRLF);
        int i2 = 0;
        while (true) {
            if (i2 >= strArrSplit.length) {
                i2 = -1;
                break;
            }
            if (strArrSplit[i2].startsWith("m=audio")) {
                break;
            }
            i2++;
        }
        if (i2 == -1) {
            c(axbVar, xwbVar, "failed to find m=audio line in sdp");
            return str;
        }
        vxf vxfVarA = vxf.a(i2, strArrSplit[i2]);
        if (vxfVarA == null) {
            c(axbVar, xwbVar, "failed to parse m=audio line");
            return str;
        }
        for (int i3 = i2 + 1; i3 < strArrSplit.length && !strArrSplit[i3].startsWith("m=audio"); i3++) {
            vxfVarA.e(i3, strArrSplit[i3]);
        }
        if (!(!vxfVarA.b("opus").isEmpty())) {
            c(axbVar, xwbVar, "failed to find desired codec");
            return str;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = vxfVarA.b("opus").iterator();
        String str8 = null;
        String str9 = null;
        while (it.hasNext()) {
            pxf pxfVar = (pxf) it.next();
            String str10 = pxfVar.a;
            Iterator it2 = pxfVar.c.iterator();
            while (it2.hasNext()) {
                String str11 = (String) it2.next();
                arrayList.add(str11);
                if (str11.startsWith("a=fmtp:")) {
                    str9 = str11;
                }
            }
            str8 = str10;
        }
        if (str8 == null) {
            c(axbVar, xwbVar, "failed to find desired lines");
            return str;
        }
        if (str9 != null) {
            if (str9.startsWith("a=fmtp:") && (iIndexOf = str9.indexOf(32, 6)) >= 0) {
                String strSubstring2 = str9.substring(0, iIndexOf);
                String strSubstring3 = str9.substring(iIndexOf + 1);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String[] strArrSplit2 = strSubstring3.split(";");
                int length = strArrSplit2.length;
                str5 = str9;
                int i4 = 0;
                while (i4 < length) {
                    String[] strArr = strArrSplit2;
                    String strTrim = strArrSplit2[i4].trim();
                    int i5 = length;
                    int iIndexOf2 = strTrim.indexOf(61);
                    if (iIndexOf2 < 0) {
                        str7 = str8;
                        strSubstring = null;
                    } else {
                        str7 = str8;
                        String strSubstring4 = strTrim.substring(0, iIndexOf2);
                        strSubstring = strTrim.substring(iIndexOf2 + 1);
                        strTrim = strSubstring4;
                    }
                    linkedHashMap.put(strTrim, strSubstring);
                    i4++;
                    length = i5;
                    strArrSplit2 = strArr;
                    str8 = str7;
                }
                str4 = str8;
                i = 0;
                v2bVar = new v2b(strSubstring2, linkedHashMap);
            } else {
                str4 = str8;
                str5 = str9;
                v2bVar = null;
                i = 0;
            }
            if (v2bVar == null || !v2bVar.b(str2, str3, axbVar, xwbVar)) {
                return str;
            }
            string = v2bVar.toString();
        } else {
            str4 = str8;
            str5 = str9;
            i = 0;
            string = null;
        }
        StringBuilder sb = new StringBuilder();
        if (string == null) {
            int i6 = i;
            while (i6 < strArrSplit.length) {
                String str12 = strArrSplit[i6];
                sb.append(str12);
                sb.append(HTTP.CRLF);
                i6++;
                int i7 = i6 < strArrSplit.length ? 1 : i;
                if (!arrayList.contains(str12) || (i7 != 0 && arrayList.contains(strArrSplit[i6]))) {
                    str6 = str4;
                } else {
                    str6 = str4;
                    v2b v2bVar2 = new v2b("a=fmtp:".concat(str6), (LinkedHashMap) null);
                    if (v2bVar2.b(str2, str3, axbVar, xwbVar)) {
                        sb.append(v2bVar2);
                        sb.append(HTTP.CRLF);
                    }
                }
                str4 = str6;
            }
        } else {
            int length2 = strArrSplit.length;
            while (i < length2) {
                String str13 = strArrSplit[i];
                String str14 = str5;
                if (str13.equals(str14)) {
                    sb.append(string);
                } else {
                    sb.append(str13);
                }
                sb.append(HTTP.CRLF);
                i++;
                str5 = str14;
            }
        }
        return sb.toString();
    }

    public static List f(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new j07(0, iArr.length, iArr);
    }

    public static ArrayList g(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static byte[] h(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static final int i(Spanned spanned) {
        Object[] spans;
        int iHashCode = spanned.toString().hashCode();
        try {
            spans = spanned.getSpans(0, spanned.length(), Object.class);
        } catch (Throwable unused) {
            spans = null;
        }
        if (spans == null) {
            return iHashCode;
        }
        int length = (iHashCode * 31) + spans.length;
        for (Object obj : spans) {
            if (obj != null) {
                if (obj != spanned) {
                    length = (length * 31) + obj.hashCode();
                }
                length = spanned.getSpanFlags(obj) + ((spanned.getSpanEnd(obj) + ((spanned.getSpanStart(obj) + (length * 31)) * 31)) * 31);
            }
        }
        return length;
    }

    public static final byte j(char c2) {
        if (c2 < '~') {
            return v12.b[c2];
        }
        return (byte) 0;
    }

    public static final void k(File file) throws IOException {
        File parentFile;
        if (file.exists() && file.canWrite()) {
            return;
        }
        File parentFile2 = file.getParentFile();
        if (parentFile2 != null && !parentFile2.exists() && (parentFile = file.getParentFile()) != null && !parentFile.mkdirs()) {
            throw new IOException("Can't create log file parent dirs=" + file.getAbsoluteFile());
        }
        if (!file.createNewFile()) {
            throw new IOException(rf0.h("Can't create log file=", file.getAbsolutePath()));
        }
        if (!file.canWrite()) {
            throw new IOException(rf0.h("Can't write to file=", file.getAbsolutePath()));
        }
    }

    public static int l(long j) {
        int i = (int) j;
        a06.j(j, "Out of range: %s", ((long) i) == j);
        return i;
    }

    public static final ys0 m(tr6 tr6Var, ys0 ys0Var, ys0 ys0Var2, at6 at6Var) {
        String str;
        rr6 rr6Var = rr6.a;
        rr6 rr6Var2 = tr6Var.a;
        if (rr6Var2 == rr6Var) {
            return ys0Var;
        }
        if (rr6Var2 == rr6.b) {
            return ys0Var2;
        }
        if (rr6Var2 != rr6.c || (str = tr6Var.u) == null) {
            return null;
        }
        return (ys0) at6Var.get(str);
    }

    public static String n(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (i == 0) {
                stringBuffer.append(Character.toLowerCase(cCharAt));
            } else if (Character.isUpperCase(cCharAt)) {
                stringBuffer.append('_');
                stringBuffer.append(Character.toLowerCase(cCharAt));
            } else {
                stringBuffer.append(cCharAt);
            }
        }
        return stringBuffer.toString();
    }

    public static void o(String str, xwb xwbVar) {
        String[] strArrSplit = str.split(HTTP.CRLF);
        vxf vxfVarB = b(true, strArrSplit, xwbVar);
        if (vxfVarB == null) {
            xwbVar.log("CodecPrefUtil", "dumpCodecs: failed to parse m=audio line");
        } else {
            xwbVar.log("CodecPrefUtil", "dumpCodecs: m=audio section priority:");
            Iterator it = vxfVarB.d.entrySet().iterator();
            while (it.hasNext()) {
                xwbVar.log("CodecPrefUtil", "dumpCodecs: " + ((pxf) ((Map.Entry) it.next()).getValue()).b);
            }
        }
        vxf vxfVarB2 = b(false, strArrSplit, xwbVar);
        if (vxfVarB2 == null) {
            xwbVar.log("CodecPrefUtil", "dumpCodecs: failed to parse m=video line");
            return;
        }
        xwbVar.log("CodecPrefUtil", "dumpCodecs: m=video section priority:");
        Iterator it2 = vxfVarB2.d.entrySet().iterator();
        while (it2.hasNext()) {
            xwbVar.log("CodecPrefUtil", "dumpCodecs: " + ((pxf) ((Map.Entry) it2.next()).getValue()).b);
        }
    }

    public static final hu3 p(hu3 hu3Var, hu3 hu3Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) hu3Var.fold(bool, new vg0(10))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) hu3Var2.fold(bool, new vg0(10))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return hu3Var.plus(hu3Var2);
        }
        bw4 bw4Var = bw4.a;
        hu3 hu3Var3 = (hu3) hu3Var.fold(bw4Var, new vg0(11));
        Object objFold = hu3Var2;
        if (zBooleanValue2) {
            objFold = hu3Var2.fold(bw4Var, new vg0(12));
        }
        return hu3Var3.plus((hu3) objFold);
    }

    public static final String q(long j) {
        return String.format("%6s", Arrays.copyOf(new Object[]{j <= ((long) (-999500000)) ? wn6.k(new StringBuilder(), (j - 500000000) / 1000000000, " s ") : j <= ((long) (-999500)) ? wn6.k(new StringBuilder(), (j - 500000) / 1000000, " ms") : j <= 0 ? wn6.k(new StringBuilder(), (j - 500) / 1000, " µs") : j < ((long) 999500) ? wn6.k(new StringBuilder(), (j + 500) / 1000, " µs") : j < ((long) 999500000) ? wn6.k(new StringBuilder(), (j + 500000) / 1000000, " ms") : wn6.k(new StringBuilder(), (j + 500000000) / 1000000000, " s ")}, 1));
    }

    public static int r(byte[] bArr) {
        boolean z = bArr.length >= 4;
        int length = bArr.length;
        if (!z) {
            throw new IllegalArgumentException(n06.x("array too small: %s < %s", Integer.valueOf(length), 4));
        }
        return (bArr[3] & 255) | (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Collection s(android.content.Context r24, defpackage.g15 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xie.s(android.content.Context, g15):java.util.Collection");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String t(android.content.ContentResolver r5, android.net.Uri r6, defpackage.g15 r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "xie"
            r1 = 0
            java.lang.String r2 = "r"
            android.content.res.AssetFileDescriptor r5 = r5.openAssetFileDescriptor(r6, r2)     // Catch: java.lang.Throwable -> L34 java.lang.Exception -> L37
            if (r5 != 0) goto L1c
            java.lang.String r6 = "getVCardStringFromUri: failed to get file descriptor"
            defpackage.udd.s(r0, r6, r1)     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1a
            if (r5 == 0) goto L15
            r5.close()     // Catch: java.lang.Exception -> L15
        L15:
            return r1
        L16:
            r2 = r1
            goto L3a
        L18:
            r6 = move-exception
            goto L59
        L1a:
            r6 = move-exception
            goto L16
        L1c:
            java.io.FileInputStream r6 = r5.createInputStream()     // Catch: java.lang.Throwable -> L18 java.lang.Exception -> L1a
            java.lang.String r7 = defpackage.ete.F(r6)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2f
            defpackage.ete.o(r6)
            r5.close()     // Catch: java.lang.Exception -> L2a
        L2a:
            return r7
        L2b:
            r7 = move-exception
            r1 = r6
            r6 = r7
            goto L59
        L2f:
            r2 = move-exception
            r4 = r2
            r2 = r6
            r6 = r4
            goto L3a
        L34:
            r6 = move-exception
            r5 = r1
            goto L59
        L37:
            r6 = move-exception
            r5 = r1
            r2 = r5
        L3a:
            java.lang.String r3 = "getVCardStringFromUri: failed to get vCardString from Uri"
            defpackage.udd.s(r0, r3, r6)     // Catch: java.lang.Throwable -> L57
            ru.ok.tamtam.util.HandledException r6 = new ru.ok.tamtam.util.HandledException     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "getVCardStringFromUri failed"
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L57
            r4a r7 = (defpackage.r4a) r7     // Catch: java.lang.Throwable -> L57
            r0 = 1
            r7.c(r6, r0)     // Catch: java.lang.Throwable -> L57
            defpackage.ete.o(r2)
            if (r5 == 0) goto L54
            r5.close()     // Catch: java.lang.Exception -> L54
        L54:
            return r1
        L55:
            r1 = r2
            goto L59
        L57:
            r6 = move-exception
            goto L55
        L59:
            defpackage.ete.o(r1)
            if (r5 == 0) goto L61
            r5.close()     // Catch: java.lang.Exception -> L61
        L61:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xie.t(android.content.ContentResolver, android.net.Uri, g15):java.lang.String");
    }

    public static SparseArray u(Context context, List list, g15 g15Var) {
        SparseArray sparseArray = new SparseArray(list.size());
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver == null) {
            udd.r("xie", "getVCardsByPhoneContactIds failed: contentResolver is null");
            return sparseArray;
        }
        Cursor cursorQuery = null;
        try {
            try {
                String strJoin = TextUtils.join(",", list);
                cursorQuery = contentResolver.query(ContactsContract.Contacts.CONTENT_URI, b, "_id IN (" + strJoin + ")", null, null);
            } catch (Exception e) {
                udd.s("xie", "getVCardsByPhoneContactIds failed", e);
                ((r4a) g15Var).c(new HandledException("getVCardsByPhoneContactIds failed"), true);
                if (0 != 0 && !cursorQuery.isClosed()) {
                }
            }
            if (cursorQuery == null) {
                udd.r("xie", "getVCardsByPhoneContactIds failed: cursor is null");
                return sparseArray;
            }
            int columnIndex = cursorQuery.getColumnIndex("_id");
            int columnIndex2 = cursorQuery.getColumnIndex("lookup");
            while (cursorQuery.moveToNext()) {
                int i = cursorQuery.getInt(columnIndex);
                String string = cursorQuery.getString(columnIndex2);
                if (r1g.p(string)) {
                    udd.r("xie", "getVCardsByPhoneContactIds failed: lookupKey is empty or null");
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return sparseArray;
                }
                String strT = t(contentResolver, Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_VCARD_URI, string), g15Var);
                if (!r1g.p(strT)) {
                    sparseArray.put(i, strT);
                }
            }
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            return sparseArray;
        } finally {
            if (0 != 0 && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
    }

    public static int v(int i, int i2, int i3, int[] iArr) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static final String w(rr3 rr3Var) {
        return rr3Var.getClass().getName() + "@" + rr3Var.hashCode();
    }

    public static final hu3 x(ou3 ou3Var, hu3 hu3Var) {
        hu3 hu3VarP = p(ou3Var.getCoroutineContext(), hu3Var, true);
        ha4 ha4Var = oi4.a;
        return (hu3VarP == ha4Var || hu3VarP.get(cqc.c) != null) ? hu3VarP : hu3VarP.plus(ha4Var);
    }

    public static void y(Context context, o10 o10Var, mg5 mg5Var) throws FileNotFoundException {
        int i = 1;
        File fileH = mg5Var.h(o10Var);
        if (!fileH.exists()) {
            throw new FileNotFoundException("attach file not found");
        }
        String strS = js.s(o10Var.j.c);
        if (!"application/vnd.android.package-archive".equals(strS)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setFlags(1);
            intent.setDataAndType(mg5Var.f(context, fileH), strS != null ? strS : "*/*");
            if (strS == null) {
                context.startActivity(intent);
                return;
            }
            try {
                context.startActivity(intent);
                return;
            } catch (Exception unused) {
                intent.setDataAndType(mg5Var.f(context, fileH), "*/*");
                context.startActivity(intent);
                return;
            }
        }
        try {
            if (context.getPackageManager().canRequestPackageInstalls()) {
                at7.L(new nm(context, i));
            }
        } catch (SecurityException e) {
            udd.s("xie", "fail to install apk", e);
            if (e.toString().contains("REQUEST_INSTALL_PACKAGES")) {
                Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent2.setDataAndType(mg5Var.f(context, fileH), strS);
                context.startActivity(intent2);
            }
        }
    }

    public static void z(Context context, xm8 xm8Var, o10 o10Var, to8 to8Var, mg5 mg5Var) {
        try {
            ((o2a) vl.b()).b().f("ACTION_FILE_OPEN_VIEWER");
            y(context, o10Var, mg5Var);
        } catch (FileNotFoundException unused) {
            udd.s("xie", "file attach file not found", null);
            a06.H(0, context, context.getString(cic.b0));
            to8Var.u(xm8Var.a, o10Var.q, g10.a);
        } catch (Exception e) {
            udd.s("xie", "cant open file attach.", e);
            a06.H(0, context, context.getString(cic.t));
        }
    }
}
