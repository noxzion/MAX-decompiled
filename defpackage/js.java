package defpackage;

import android.R;
import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ColorStateListDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraCharacteristics;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.RemoteException;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.view.Menu;
import android.webkit.MimeTypeMap;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.coroutines.Continuation;
import org.apache.http.HttpStatus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes.dex */
public abstract class js {
    public static final Continuation[] a = new Continuation[0];
    public static final xb4 b = new xb4(4);
    public static final Object c = new Object();
    public static final /* synthetic */ int d = 0;
    public static ScheduledExecutorService e;
    public static sma f;

    public static long A(long... jArr) {
        if (jArr.length <= 0) {
            throw new IllegalArgumentException();
        }
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    public static void B(at4 at4Var, ByteBuffer byteBuffer, int i, long j) {
        int iB;
        byteBuffer.position(0);
        byteBuffer.limit(i);
        while (byteBuffer.remaining() > 0 && (iB = at4Var.b(j, byteBuffer)) != -1) {
            j += iB;
        }
        if (byteBuffer.remaining() > 0) {
            throw new d49("ELF file truncated");
        }
        byteBuffer.position(0);
    }

    public static void C(String str, boolean z, f03 f03Var) {
        if (z) {
            ((i03) f03Var).l("app.chat.background.dark.id", str);
        } else {
            ((i03) f03Var).l("app.chat.background.light.id", str);
        }
    }

    public static final void D(Drawable drawable, int i) {
        if (drawable != null) {
            um4.g(drawable, i);
            um4.i(drawable, PorterDuff.Mode.SRC_IN);
        }
    }

    public static final void E(ProgressBar progressBar, int i) {
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        if (indeterminateDrawable == null) {
            indeterminateDrawable = progressBar.getProgressDrawable();
        }
        if (indeterminateDrawable != null) {
            D(indeterminateDrawable, i);
        }
    }

    public static JSONArray F(Iterable iterable) throws JSONException {
        String str;
        JSONArray jSONArray = new JSONArray();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            d3d d3dVar = (d3d) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("versionName", d3dVar.b);
            jSONObject.put("versionCode", d3dVar.a);
            jSONObject.put("environment", d3dVar.c);
            jSONObject.put("sessionUuid", d3dVar.d);
            jSONObject.put("processName", d3dVar.e);
            int i = d3dVar.f;
            if (i == 1) {
                str = "BLANK";
            } else if (i == 2) {
                str = "CRASH";
            } else if (i == 3) {
                str = "ANR";
            } else {
                if (i != 4) {
                    throw null;
                }
                str = "NATIVE";
            }
            jSONObject.put("status", str);
            z9d z9dVar = d3dVar.g;
            jSONObject.put("maxSeverity", z9dVar != null ? z9dVar.equals(z9d.c) ? "FATAL" : z9dVar.equals(z9d.o) ? "ERROR" : z9dVar.equals(z9d.X) ? "WARNING" : z9dVar.equals(z9d.Y) ? "NOTICE" : z9dVar.equals(z9d.Z) ? "INFO" : "DEBUG" : null);
            jSONObject.put("isInBackground", d3dVar.h);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static ArrayList G(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                arrayList.add(Long.valueOf(jSONArray.getLong(i)));
            }
            return arrayList;
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static RectF H(float[] fArr) {
        RectF rectF = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        for (int i = 1; i < fArr.length; i += 2) {
            float fRound = Math.round(fArr[i - 1] * 10.0f) / 10.0f;
            float fRound2 = Math.round(fArr[i] * 10.0f) / 10.0f;
            float f2 = rectF.left;
            if (fRound < f2) {
                f2 = fRound;
            }
            rectF.left = f2;
            float f3 = rectF.top;
            if (fRound2 < f3) {
                f3 = fRound2;
            }
            rectF.top = f3;
            float f4 = rectF.right;
            if (fRound <= f4) {
                fRound = f4;
            }
            rectF.right = fRound;
            float f5 = rectF.bottom;
            if (fRound2 <= f5) {
                fRound2 = f5;
            }
            rectF.bottom = fRound2;
        }
        rectF.sort();
        return rectF;
    }

    public static final void I(bve bveVar) {
        bveVar.c(z24.class, new w8d(14));
        bveVar.e(i57.class, new vrd(25));
        bveVar.e(m53.class, new vrd(26));
        bveVar.e(p86.class, new yud(1));
        bveVar.e(b96.class, new yud(2));
        bveVar.e(kff.class, new yud(3));
        bveVar.c(pf4.class, new w8d(15));
        bveVar.c(q57.class, new w8d(16));
        bveVar.c(q57.class, new w8d(17));
        bveVar.c(q57.class, new w8d(18));
        bveVar.c(q57.class, new w8d(19));
        bveVar.c(q57.class, new w8d(20));
        bveVar.c(pf4.class, new w8d(21));
        bveVar.c(q57.class, new w8d(22));
        bveVar.c(pf4.class, new w8d(13));
    }

    public static void a(wce wceVar, TextView textView, int i) {
        int i2 = wceVar.k;
        int i3 = wceVar.l;
        textView.setBackground(swb.c(i2, wceVar.i, n1g.c0(i2, 0.3f), i));
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{-16842910}, new int[0]}, new int[]{i3, i3, i3}));
    }

    public static final void b(wce wceVar, Menu menu, Integer num) {
        if (menu == null) {
            return;
        }
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            Drawable icon = menu.getItem(i).getIcon();
            if (icon != null) {
                D(icon, num != null ? num.intValue() : wceVar.w);
            }
        }
    }

    public static final void c(wce wceVar, SwitchCompat switchCompat) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        switchCompat.setTextColor(wceVar.F);
        if (wceVar.equals(db4.e0) || (num = wceVar.W) == null || (num2 = wceVar.V) == null || (num3 = wceVar.Y) == null || (num4 = wceVar.X) == null) {
            return;
        }
        switchCompat.setThumbTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{num.intValue(), num2.intValue()}));
        switchCompat.setTrackTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{num3.intValue(), num4.intValue()}));
    }

    public static final void d(wce wceVar, Toolbar toolbar, TextView textView, TextView textView2, int i, int i2) {
        if (toolbar != null) {
            toolbar.setPopupTheme(wceVar.j);
            toolbar.setBackgroundColor(wceVar.N);
            Drawable navigationIcon = toolbar.getNavigationIcon();
            int i3 = wceVar.w;
            if (navigationIcon != null) {
                navigationIcon.mutate();
                navigationIcon.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
            }
            Drawable overflowIcon = toolbar.getOverflowIcon();
            if (overflowIcon != null) {
                D(overflowIcon, i3);
            }
            try {
                Field declaredField = Toolbar.class.getDeclaredField("x0");
                declaredField.setAccessible(true);
                ((Drawable) declaredField.get(toolbar)).mutate().setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
            } catch (Exception e2) {
                udd.s("ThemeHelper", "applyToToolbar: ", e2);
            }
        }
        if (textView != null) {
            textView.setTextColor(i);
        }
        if (textView2 != null) {
            textView2.setTextColor(i2);
        }
    }

    public static String e(String str) {
        if (r1g.p(str) || ".".equals(str) || "..".equals(str)) {
            return "(invalid)";
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 0 && cCharAt <= 31) || cCharAt == '\"' || cCharAt == '*' || cCharAt == '/' || cCharAt == ':' || cCharAt == '<' || cCharAt == '\\' || cCharAt == '|' || cCharAt == 127 || cCharAt == '>' || cCharAt == '?') {
                sb.append('_');
            } else {
                sb.append(cCharAt);
            }
        }
        byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
        if (bytes.length > 255) {
            while (bytes.length > 252) {
                sb.deleteCharAt(sb.length() / 2);
                bytes = sb.toString().getBytes(StandardCharsets.UTF_8);
            }
            sb.insert(sb.length() / 2, "...");
        }
        return sb.toString();
    }

    public static final String f(Long l, Long l2) {
        int iCompareTo = l2.compareTo(l);
        return iCompareTo > 0 ? "<" : iCompareTo < 0 ? ">" : "=";
    }

    public static au9 g(OneMeRoomDatabase oneMeRoomDatabase, String[] strArr, Callable callable) {
        int i = 0;
        Executor executor = oneMeRoomDatabase.b;
        if (executor == null) {
            executor = null;
        }
        oid oidVar = cnc.a;
        y15 y15Var = new y15(executor, false);
        ox7 ox7Var = new ox7(callable);
        return new au9(new ov9(new n73(2, new w48(strArr, 27, oneMeRoomDatabase)).r(y15Var), y15Var, 1).n(y15Var), new ss8(29, ox7Var), i);
    }

    public static float h(float f2, float f3, float f4) {
        float f5 = f2 / (f4 / 2.0f);
        float f6 = f3 / 2.0f;
        if (f5 < 1.0f) {
            return (f6 * f5 * f5 * f5) + 0.0f;
        }
        float f7 = f5 - 2.0f;
        return (((f7 * f7 * f7) + 2.0f) * f6) + 0.0f;
    }

    public static final int i(int i, Object obj) {
        return (i * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public static String[] j(at4 at4Var) {
        long jV;
        long jV2;
        long jV3;
        long jV4;
        long j;
        long jV5;
        int i;
        long j2;
        long j3;
        long jV6;
        long j4;
        char c2;
        long jV7;
        long j5;
        long jV8;
        int i2;
        long jV9;
        long jV10;
        long jV11;
        int i3 = 8;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jV12 = v(at4Var, byteBufferAllocate, 0L);
        if (jV12 != 1179403647) {
            throw new d49("file is not ELF: magic is 0x" + Long.toHexString(jV12) + ", it should be " + Long.toHexString(1179403647L));
        }
        B(at4Var, byteBufferAllocate, 1, 4L);
        boolean z = ((short) (byteBufferAllocate.get() & 255)) == 1;
        B(at4Var, byteBufferAllocate, 1, 5L);
        if (((short) (byteBufferAllocate.get() & 255)) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        if (z) {
            jV = v(at4Var, byteBufferAllocate, 28L);
        } else {
            B(at4Var, byteBufferAllocate, 8, 32L);
            jV = byteBufferAllocate.getLong();
        }
        if (z) {
            B(at4Var, byteBufferAllocate, 2, 44L);
            jV2 = byteBufferAllocate.getShort() & 65535;
        } else {
            B(at4Var, byteBufferAllocate, 2, 56L);
            jV2 = byteBufferAllocate.getShort() & 65535;
        }
        B(at4Var, byteBufferAllocate, 2, z ? 42L : 54L);
        int i4 = byteBufferAllocate.getShort() & 65535;
        if (jV2 == 65535) {
            if (z) {
                jV11 = v(at4Var, byteBufferAllocate, 32L);
            } else {
                B(at4Var, byteBufferAllocate, 8, 40L);
                jV11 = byteBufferAllocate.getLong();
            }
            jV2 = z ? v(at4Var, byteBufferAllocate, jV11 + 28) : v(at4Var, byteBufferAllocate, jV11 + 44);
        }
        long j6 = jV;
        long j7 = 0;
        while (true) {
            if (j7 >= jV2) {
                jV3 = 0;
                break;
            }
            if ((z ? v(at4Var, byteBufferAllocate, j6) : v(at4Var, byteBufferAllocate, j6)) != 2) {
                j6 += i4;
                j7++;
            } else if (z) {
                jV3 = v(at4Var, byteBufferAllocate, j6 + 4);
            } else {
                B(at4Var, byteBufferAllocate, 8, j6 + 8);
                jV3 = byteBufferAllocate.getLong();
            }
        }
        if (jV3 == 0) {
            throw new d49("ELF file does not contain dynamic linking information");
        }
        long j8 = jV3;
        int i5 = 0;
        long j9 = 0;
        while (true) {
            if (z) {
                jV4 = v(at4Var, byteBufferAllocate, j8);
            } else {
                B(at4Var, byteBufferAllocate, i3, j8);
                jV4 = byteBufferAllocate.getLong();
            }
            char c3 = 65535;
            if (jV4 != 1) {
                j = jV3;
                if (jV4 == 5) {
                    if (z) {
                        jV5 = v(at4Var, byteBufferAllocate, j8 + 4);
                    } else {
                        B(at4Var, byteBufferAllocate, 8, j8 + 8);
                        jV5 = byteBufferAllocate.getLong();
                    }
                    j9 = jV5;
                }
            } else {
                if (i5 == Integer.MAX_VALUE) {
                    throw new d49("malformed DT_NEEDED section");
                }
                i5++;
                j = jV3;
            }
            j8 += z ? 8L : 16L;
            if (jV4 != 0) {
                jV2 = jV2;
                jV3 = j;
                i3 = 8;
            } else {
                if (j9 == 0) {
                    throw new d49("Dynamic section string-table not found");
                }
                long j10 = jV;
                int i6 = 0;
                while (true) {
                    if (i6 >= jV2) {
                        i = i5;
                        j2 = 0;
                        j3 = 0;
                        break;
                    }
                    if ((z ? v(at4Var, byteBufferAllocate, j10) : v(at4Var, byteBufferAllocate, j10)) == 1) {
                        if (z) {
                            j5 = jV2;
                            jV8 = v(at4Var, byteBufferAllocate, j10 + 8);
                        } else {
                            j5 = jV2;
                            B(at4Var, byteBufferAllocate, 8, j10 + 16);
                            jV8 = byteBufferAllocate.getLong();
                        }
                        if (z) {
                            jV9 = v(at4Var, byteBufferAllocate, j10 + 20);
                            i2 = i4;
                            i = i5;
                        } else {
                            i2 = i4;
                            i = i5;
                            B(at4Var, byteBufferAllocate, 8, j10 + 40);
                            jV9 = byteBufferAllocate.getLong();
                        }
                        if (jV8 > j9 || j9 >= jV9 + jV8) {
                            i4 = i2;
                        } else {
                            if (z) {
                                jV10 = v(at4Var, byteBufferAllocate, j10 + 4);
                            } else {
                                B(at4Var, byteBufferAllocate, 8, j10 + 8);
                                jV10 = byteBufferAllocate.getLong();
                            }
                            j3 = jV10 + (j9 - jV8);
                            j2 = 0;
                        }
                    } else {
                        i = i5;
                        j5 = jV2;
                    }
                    j10 += i4;
                    i6++;
                    i5 = i;
                    jV2 = j5;
                }
                if (j3 == j2) {
                    throw new d49("did not find file offset of DT_STRTAB table");
                }
                int i7 = i;
                String[] strArr = new String[i7];
                long j11 = j;
                int i8 = 0;
                while (true) {
                    if (z) {
                        jV6 = v(at4Var, byteBufferAllocate, j11);
                    } else {
                        B(at4Var, byteBufferAllocate, 8, j11);
                        jV6 = byteBufferAllocate.getLong();
                    }
                    if (jV6 == 1) {
                        if (z) {
                            jV7 = v(at4Var, byteBufferAllocate, j11 + 4);
                        } else {
                            B(at4Var, byteBufferAllocate, 8, j11 + 8);
                            jV7 = byteBufferAllocate.getLong();
                        }
                        long j12 = jV7 + j3;
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            long j13 = j12 + 1;
                            j4 = j3;
                            B(at4Var, byteBufferAllocate, 1, j12);
                            short s = (short) (byteBufferAllocate.get() & 255);
                            if (s == 0) {
                                break;
                            }
                            sb.append((char) s);
                            j12 = j13;
                            j3 = j4;
                        }
                        strArr[i8] = sb.toString();
                        c2 = 65535;
                        if (i8 == Integer.MAX_VALUE) {
                            throw new d49("malformed DT_NEEDED section");
                        }
                        i8++;
                    } else {
                        j4 = j3;
                        c2 = c3;
                    }
                    j11 += z ? 8L : 16L;
                    if (jV6 == 0) {
                        if (i8 == i7) {
                            return strArr;
                        }
                        throw new d49("malformed DT_NEEDED section");
                    }
                    c3 = c2;
                    j3 = j4;
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static ArrayList k(String str) throws JSONException {
        int i;
        z9d z9dVar;
        JSONArray jSONArray = new JSONArray(str);
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            String string = jSONObject.getString("versionName");
            long j = jSONObject.getLong("versionCode");
            String strOptString = jSONObject.optString("environment", "");
            String str2 = strOptString.length() > 0 ? strOptString : null;
            String strOptString2 = jSONObject.optString("sessionUuid", "");
            if (strOptString2.length() <= 0) {
                strOptString2 = null;
            }
            if (strOptString2 == null) {
                strOptString2 = UUID.randomUUID().toString();
            }
            String strOptString3 = jSONObject.optString("processName", "");
            if (strOptString3.length() <= 0) {
                strOptString3 = null;
            }
            String string2 = jSONObject.getString("status");
            if (string2 == null) {
                throw new NullPointerException("Name is null");
            }
            if (string2.equals("BLANK")) {
                i = 1;
            } else if (string2.equals("CRASH")) {
                i = 2;
            } else if (string2.equals("ANR")) {
                i = 3;
            } else {
                if (!string2.equals("NATIVE")) {
                    throw new IllegalArgumentException("No enum constant ru.ok.tracer.session.SessionState.Status.".concat(string2));
                }
                i = 4;
            }
            String strOptString4 = jSONObject.optString("maxSeverity", "");
            if (strOptString4.length() <= 0) {
                strOptString4 = null;
            }
            if (strOptString4 != null) {
                int iHashCode = strOptString4.hashCode();
                z9dVar = z9d.w0;
                switch (iHashCode) {
                    case -1986360616:
                        if (strOptString4.equals("NOTICE")) {
                            z9dVar = z9d.Y;
                            break;
                        } else {
                            break;
                        }
                    case 2251950:
                        if (strOptString4.equals("INFO")) {
                            z9dVar = z9d.Z;
                            break;
                        } else {
                            break;
                        }
                    case 64921139:
                        strOptString4.equals("DEBUG");
                        break;
                    case 66247144:
                        if (strOptString4.equals("ERROR")) {
                            z9dVar = z9d.o;
                            break;
                        } else {
                            break;
                        }
                    case 66665700:
                        if (strOptString4.equals("FATAL")) {
                            z9dVar = z9d.c;
                            break;
                        } else {
                            break;
                        }
                    case 1842428796:
                        if (strOptString4.equals("WARNING")) {
                            z9dVar = z9d.X;
                            break;
                        } else {
                            break;
                        }
                }
            } else {
                z9dVar = null;
            }
            arrayList.add(new d3d(j, string, str2, strOptString2, strOptString3, i, z9dVar, jSONObject.optBoolean("isInBackground")));
        }
        return arrayList;
    }

    public static String l(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 2) {
            return null;
        }
        String str = pathSegments.get(0);
        if (r1g.p(str) || !str.equalsIgnoreCase("external_files")) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.fromFile(Environment.getExternalStorageDirectory()).buildUpon();
        for (int i = 1; i < pathSegments.size(); i++) {
            builderBuildUpon.appendPath(pathSegments.get(i));
        }
        String path = builderBuildUpon.build().getPath();
        if (lp.o(path)) {
            return path;
        }
        return null;
    }

    public static String m(f03 f03Var, boolean z) {
        return z ? ((i03) f03Var).g.getString("app.chat.background.dark.id", null) : ((i03) f03Var).g.getString("app.chat.background.light.id", null);
    }

    public static ColorStateList n(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (drawable instanceof ColorStateListDrawable) {
            return ((ColorStateListDrawable) drawable).getColorStateList();
        }
        return null;
    }

    public static float[] o(RectF rectF) {
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        return new float[]{f2, f3, f4, f3, f4, f5, f2, f5};
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[PHI: r10
  0x0065: PHI (r10v4 android.database.Cursor) = (r10v3 android.database.Cursor), (r10v5 android.database.Cursor) binds: [B:33:0x007a, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String p(android.content.Context r10, android.net.Uri r11, java.lang.String r12, java.lang.String[] r13) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "file://"
            java.lang.String r1 = java.util.Arrays.toString(r13)
            java.lang.Object[] r1 = new java.lang.Object[]{r11, r12, r1}
            java.lang.String r2 = "getDataColumn: uri = %s, selection = %s, selection args = %s"
            java.lang.String r3 = "js"
            defpackage.udd.p(r3, r2, r1)
            java.lang.String r1 = "_data"
            java.lang.String[] r6 = new java.lang.String[]{r1}
            r2 = 0
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            r9 = 0
            r5 = r11
            r7 = r12
            r8 = r13
            android.database.Cursor r10 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6b
            if (r10 == 0) goto L63
            boolean r12 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            if (r12 == 0) goto L63
            int r12 = r10.getColumnIndexOrThrow(r1)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            java.lang.String r12 = r10.getString(r12)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            boolean r13 = defpackage.r1g.p(r12)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            if (r13 == 0) goto L3e
            r10.close()
            return r2
        L3e:
            java.lang.String r13 = "/"
            boolean r13 = r12.startsWith(r13)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            if (r13 == 0) goto L4a
            r10.close()
            return r12
        L4a:
            boolean r13 = r12.startsWith(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            if (r13 == 0) goto L5f
            java.lang.String r13 = ""
            java.lang.String r11 = r12.replace(r0, r13)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            r10.close()
            return r11
        L5a:
            r11 = move-exception
            r2 = r10
            goto L7e
        L5d:
            r12 = move-exception
            goto L6d
        L5f:
            r10.close()
            return r2
        L63:
            if (r10 == 0) goto L7d
        L65:
            r10.close()
            goto L7d
        L69:
            r11 = move-exception
            goto L7e
        L6b:
            r12 = move-exception
            r10 = r2
        L6d:
            java.lang.String r13 = "getDataColumn: error for uri = %s, e = %s"
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L5a
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r12}     // Catch: java.lang.Throwable -> L5a
            defpackage.udd.t(r3, r13, r11)     // Catch: java.lang.Throwable -> L5a
            if (r10 == 0) goto L7d
            goto L65
        L7d:
            return r2
        L7e:
            if (r2 == 0) goto L83
            r2.close()
        L83:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.p(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static final Drawable q(int i, int i2, Context context) {
        Drawable drawableB = gq3.b(context, i);
        if (drawableB == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Drawable drawableMutate = drawableB.mutate();
        D(drawableMutate, i2);
        return drawableMutate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [cu5[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static og0 r(Context context, bd4 bd4Var) {
        ?? Query;
        PackageManager packageManager = context.getPackageManager();
        Resources resources = context.getResources();
        String str = (String) bd4Var.b;
        int i = 0;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new PackageManager.NameNotFoundException(rf0.h("No package found for authority: ", str));
        }
        ?? r6 = providerInfoResolveContentProvider.packageName;
        String str2 = (String) bd4Var.c;
        if (!r6.equals(str2)) {
            throw new PackageManager.NameNotFoundException(me4.j("Found content provider ", str, ", but package was not ", str2));
        }
        Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        xb4 xb4Var = b;
        Collections.sort(arrayList, xb4Var);
        List listL = (List) bd4Var.X;
        if (listL == null) {
            listL = xs7.L(resources, 0);
        }
        int i2 = 0;
        loop1: while (true) {
            Query = 0;
            Query = 0;
            Query = 0;
            if (i2 >= listL.size()) {
                providerInfoResolveContentProvider = null;
                break;
            }
            ArrayList arrayList2 = new ArrayList((Collection) listL.get(i2));
            Collections.sort(arrayList2, xb4Var);
            if (arrayList.size() == arrayList2.size()) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (!Arrays.equals((byte[]) arrayList.get(i3), (byte[]) arrayList2.get(i3))) {
                        break;
                    }
                }
                break loop1;
            }
            i2++;
        }
        int i4 = 1;
        if (providerInfoResolveContentProvider == null) {
            return new og0(i4, (Serializable) Query, 7);
        }
        String str3 = providerInfoResolveContentProvider.authority;
        ArrayList arrayList3 = new ArrayList();
        Uri uriBuild = new Uri.Builder().scheme("content").authority(str3).build();
        Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str3).appendPath("file").build();
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
        try {
            String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
            String[] strArr2 = {(String) bd4Var.o};
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    Query = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, strArr, "query = ?", strArr2, null, null);
                } catch (RemoteException unused) {
                }
            }
            if (Query != 0 && Query.getCount() > 0) {
                int columnIndex = Query.getColumnIndex("result_code");
                arrayList3 = new ArrayList();
                int columnIndex2 = Query.getColumnIndex("_id");
                int columnIndex3 = Query.getColumnIndex("file_id");
                int columnIndex4 = Query.getColumnIndex("font_ttc_index");
                int columnIndex5 = Query.getColumnIndex("font_weight");
                int columnIndex6 = Query.getColumnIndex("font_italic");
                while (Query.moveToNext()) {
                    arrayList3.add(new cu5(columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, Query.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, Query.getLong(columnIndex3)), columnIndex4 != -1 ? Query.getInt(columnIndex4) : 0, columnIndex5 != -1 ? Query.getInt(columnIndex5) : HttpStatus.SC_BAD_REQUEST, columnIndex6 != -1 && Query.getInt(columnIndex6) == 1, columnIndex != -1 ? Query.getInt(columnIndex) : 0));
                }
            }
            if (Query != 0) {
                Query.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            return new og0(i, (Serializable) arrayList3.toArray(new cu5[0]), 7);
        } catch (Throwable th) {
            if (Query != 0) {
                Query.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
            throw th;
        }
    }

    public static String s(String str) {
        try {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                return null;
            }
            String strSubstring = str.substring(iLastIndexOf + 1);
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(strSubstring.toLowerCase());
            return (!r1g.p(mimeTypeFromExtension) || r1g.p(strSubstring)) ? mimeTypeFromExtension : "application/".concat(strSubstring);
        } catch (Exception e2) {
            udd.r("js", "getMimeTypeFromFileName: failed, e: " + e2.toString());
            return null;
        }
    }

    public static String t(Context context, Uri uri, wu4 wu4Var) {
        try {
            String string = uri.toString();
            try {
                String path = uri.getPath();
                if (r1g.p(path)) {
                    udd.p("js", "getPath: path from uri.getPath is empty, uri = %s", string);
                } else {
                    File file = new File(path);
                    if (file.exists()) {
                        udd.q("js", "getPath: from file: " + string);
                        return file.getAbsolutePath();
                    }
                }
                File file2 = new File(uri.toString());
                if (file2.exists()) {
                    udd.q("js", "getPath: from file: " + string);
                    return file2.getAbsolutePath();
                }
            } catch (Exception e2) {
                udd.s("js", "getPath: error check file exists", e2);
            }
            char c2 = 65535;
            if (string.contains("com.google.android.apps.photos.contentprovider")) {
                try {
                    String str = string.split("/1/")[1];
                    int iIndexOf = str.indexOf("/ACTUAL");
                    if (iIndexOf != -1) {
                        uri = Uri.parse(URLDecoder.decode(str.substring(0, iIndexOf), StandardCharsets.UTF_8));
                    }
                } catch (Exception e3) {
                    udd.s("js", "getPath: error on get google photos uri", e3);
                }
            }
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                    udd.q("js", "getPath: is external document: " + uri);
                    String[] strArrSplit = DocumentsContract.getDocumentId(uri).split(":");
                    if ("primary".equalsIgnoreCase(strArrSplit[0])) {
                        return Environment.getExternalStorageDirectory() + "/" + strArrSplit[1];
                    }
                } else {
                    if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                        udd.q("js", "getPath: is download document: " + uri);
                        String documentId = DocumentsContract.getDocumentId(uri);
                        if (r1g.p(documentId) || !documentId.toLowerCase().startsWith("raw:")) {
                            return p(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(documentId).longValue()), null, null);
                        }
                        String strSubstring = documentId.substring(4);
                        if (lp.o(strSubstring)) {
                            return strSubstring;
                        }
                        return null;
                    }
                    if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                        udd.q("js", "getPath: is media document: " + uri);
                        String[] strArrSplit2 = DocumentsContract.getDocumentId(uri).split(":");
                        String str2 = strArrSplit2[0];
                        int iHashCode = str2.hashCode();
                        if (iHashCode != 93166550) {
                            if (iHashCode != 100313435) {
                                if (iHashCode == 112202875 && str2.equals(MediaStreamTrack.VIDEO_TRACK_KIND)) {
                                    c2 = 1;
                                }
                            } else if (str2.equals("image")) {
                                c2 = 0;
                            }
                        } else if (str2.equals(MediaStreamTrack.AUDIO_TRACK_KIND)) {
                            c2 = 2;
                        }
                        return p(context, c2 != 0 ? c2 != 1 ? c2 != 2 ? null : MediaStore.Audio.Media.EXTERNAL_CONTENT_URI : MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "_id=?", new String[]{strArrSplit2[1]});
                    }
                }
            } else {
                if ("content".equalsIgnoreCase(uri.getScheme())) {
                    String authority = uri.getAuthority();
                    if (!r1g.p(authority) && authority.equalsIgnoreCase(wu4Var.a)) {
                        udd.q("js", "getPath: from application content scheme: " + uri);
                        String strL = l(uri);
                        if (!r1g.p(strL)) {
                            return strL;
                        }
                    }
                    udd.q("js", "getPath: from content scheme: " + uri);
                    return p(context, uri, null, null);
                }
                if ("file".equalsIgnoreCase(uri.getScheme())) {
                    udd.q("js", "getPath: from file scheme: " + uri);
                    return uri.getPath();
                }
            }
        } catch (Exception e4) {
            udd.t("js", "getPath: error for uri %s, e: %s", uri, e4.toString());
        }
        return null;
    }

    public static final sma u(Context context) {
        sma smaVar = f;
        if (smaVar != null) {
            return smaVar;
        }
        sma smaVar2 = new sma(context.getApplicationContext());
        f = smaVar2;
        return smaVar2;
    }

    public static long v(at4 at4Var, ByteBuffer byteBuffer, long j) {
        B(at4Var, byteBuffer, 4, j);
        return byteBuffer.getInt() & 4294967295L;
    }

    public static int w(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static boolean x(ku1 ku1Var, String str) throws InitializationException {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) ku1Var.a(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (CameraAccessExceptionCompat e2) {
            throw new InitializationException(new CameraUnavailableException(e2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0106, code lost:
    
        if (r0.contains(r10.getFilesDir().getParent()) == false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean y(android.net.Uri r9, android.content.Context r10, defpackage.g15 r11) throws java.io.IOException, android.system.ErrnoException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js.y(android.net.Uri, android.content.Context, g15):boolean");
    }

    public static wve z(gwe gweVar) {
        fwe fweVar;
        vve vveVar = new vve();
        vveVar.g = rxe.UNKNOWN;
        String str = gweVar.b;
        tu1 tu1Var = gweVar.a;
        qxe qxeVar = null;
        if (tu1Var == null) {
            fweVar = null;
        } else {
            af8 af8Var = new af8();
            af8Var.d = str;
            af8Var.a = tu1Var.b;
            af8Var.b = tu1Var.a;
            af8Var.c = (String) tu1Var.c;
            fweVar = new fwe(af8Var);
        }
        vveVar.a = fweVar;
        pxe pxeVar = gweVar.i;
        if (pxeVar != null) {
            pxe pxeVar2 = new pxe();
            pxeVar2.a = pxeVar.a;
            pxeVar2.b = pxeVar.b;
            qxeVar = new qxe(pxeVar2);
        }
        vveVar.h = qxeVar;
        vveVar.g = gweVar.h;
        vveVar.b = gweVar.c;
        vveVar.c = gweVar.d;
        vveVar.d = gweVar.e;
        vveVar.f = gweVar.g;
        vveVar.e = gweVar.f;
        vveVar.i = gweVar.j;
        return new wve(vveVar);
    }
}
