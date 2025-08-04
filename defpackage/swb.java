package defpackage;

import android.R;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.location.Location;
import android.media.MediaRoute2Info;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.exoplayer2.ParserException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.protocol.HTTP;
import org.webrtc.MediaStreamTrack;

/* loaded from: classes2.dex */
public abstract class swb {
    public static final String[][] a = {new String[]{":-)", "😊"}, new String[]{":)", "😊"}, new String[]{":-(", "😞"}, new String[]{":(", "😞"}, new String[]{";-)", "😉"}, new String[]{";)", "😉"}, new String[]{":-D", "😂"}, new String[]{":D", "😂"}, new String[]{":-@", "😞"}, new String[]{":@", "😞"}, new String[]{"^o)", "😑"}, new String[]{":-S", "🙈"}, new String[]{":S", "🙈"}, new String[]{"*-)", "😏"}, new String[]{"*)", "😏"}, new String[]{":-|", "😠"}, new String[]{":|", "😠"}, new String[]{"8oI", "😡"}, new String[]{";(", "😢"}, new String[]{":'(", "😢"}, new String[]{":-P", "😜"}, new String[]{":P", "😜"}, new String[]{":-$", "😊"}, new String[]{":$", "😊"}, new String[]{":-O", "😳"}, new String[]{":O", "😳"}, new String[]{"|-)", "😪"}, new String[]{"|)", "😪"}, new String[]{"(ch)", "😊"}, new String[]{"(lo)", "😍"}, new String[]{"(sr)", "😔"}, new String[]{"|-(", "😴"}, new String[]{"|(", "😴"}, new String[]{"(H)", "😎"}, new String[]{"(hu)", "😬"}, new String[]{"(tr)", "😞"}, new String[]{"(md)", "😵"}, new String[]{"(fr)", "😄"}, new String[]{"(dt)", "😟"}, new String[]{"(sc)", "😬"}, new String[]{"(Y)", "👍"}, new String[]{"(N)", "👎"}, new String[]{"(v)", "✌"}, new String[]{"(L)", "❤"}, new String[]{"(U)", "💔"}, new String[]{"(K)", "💋"}, new String[]{"(F)", "⚘"}, new String[]{"(*)", "★"}, new String[]{"(^)", "🎂"}, new String[]{"(G)", "🎁"}, new String[]{"(B)", "🍺"}, new String[]{"(D)", "🍸"}, new String[]{"(CC)", "☕"}, new String[]{"(pi)", "🍕"}, new String[]{"(pl)", "🍴"}, new String[]{"(ic)", "🍦"}, new String[]{"($)", "💰"}, new String[]{"(co)", "💻"}, new String[]{"(so)", "⚽"}, new String[]{"(te)", "🎾"}, new String[]{"(nt)", "♬"}, new String[]{"(I)", "💡"}, new String[]{"(E)", "✉"}, new String[]{"(Z)", "👦"}, new String[]{"(X)", "👧"}, new String[]{"(S)", "🌙"}};
    public static final Object[] b = new Object[0];
    public static final ib5[] c = {new ib5("name_ulr_private", 1), new ib5("name_sleep_segment_request", 1), new ib5("get_last_activity_feature_id", 1), new ib5("support_context_feature_id", 1), new ib5("get_current_location", 2), new ib5("get_last_location_with_request", 1), new ib5("set_mock_mode_with_callback", 1), new ib5("set_mock_location_with_callback", 1), new ib5("inject_location_with_callback", 1), new ib5("location_updates_with_callback", 1), new ib5("use_safe_parcelable_in_intents", 1), new ib5("flp_debug_updates", 1), new ib5("google_location_accuracy_enabled", 1), new ib5("geofences_with_callback", 1), new ib5("location_enabled", 1)};
    public static ArrayList d;
    public static Field e;
    public static Integer f;
    public static Integer g;
    public static Integer h;
    public static boolean i;

    public static bs6 A(Object obj) {
        return obj == null ? bs6.b : new bs6(obj);
    }

    public static final boolean B(h97 h97Var) {
        return h97Var == null || h0e.c0(h97Var.a);
    }

    public static final RippleDrawable C(int i2, int i3) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        ColorDrawable colorDrawable = i2 != 0 ? new ColorDrawable(i2) : null;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(-65536);
        return new RippleDrawable(colorStateListValueOf, colorDrawable, shapeDrawable);
    }

    public static vf4 D(Context context) throws IOException {
        int memoryClass;
        long j;
        vf4 vf4Var = vf4.c;
        vf4 vf4Var2 = vf4.b;
        if (vf4Var2 != null) {
            return vf4Var2;
        }
        int i2 = Build.VERSION.SDK_INT;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        try {
        } catch (Throwable unused) {
            memoryClass = 0;
        }
        if (activityManager.isLowRamDevice()) {
            return vf4Var;
        }
        memoryClass = activityManager.getMemoryClass();
        if (Build.VERSION.SDK_INT >= 31 && Build.SOC_MODEL != null && cs.L(Build.SOC_MODEL.toUpperCase(Locale.getDefault()).hashCode(), vf4.a)) {
            return vf4Var;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < iAvailableProcessors; i5++) {
            try {
                RandomAccessFile randomAccessFile = new RandomAccessFile("/sys/devices/system/cpu/cpu" + i5 + "/cpufreq/cpuinfo_max_freq", "r");
                String line = randomAccessFile.readLine();
                if (line != null && line.length() != 0) {
                    i4 += Integer.parseInt(line) / 1000;
                    i3++;
                }
                randomAccessFile.close();
            } catch (FileNotFoundException | IOException unused2) {
            }
        }
        int iCeil = i3 == 0 ? -1 : (int) Math.ceil(i4 / i3);
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            j = memoryInfo.totalMem;
        } catch (Throwable unused3) {
            j = -1;
        }
        if (iAvailableProcessors > 2 && memoryClass > 100 && ((iAvailableProcessors > 4 || iCeil == -1 || iCeil > 1250) && (j == -1 || j >= 2147483648L))) {
            vf4Var = (iAvailableProcessors < 8 || memoryClass <= 160 || (iCeil != -1 && iCeil <= 2050)) ? vf4.o : vf4.X;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            String str = Build.MANUFACTURER;
            StringBuilder sb = new StringBuilder("selected_class = ");
            sb.append(vf4Var);
            sb.append(": (cpu_count = ");
            sb.append(iAvailableProcessors);
            sb.append(", freq = ");
            th2.l(sb, iCeil, ", memoryClass = ", memoryClass, ", android version ");
            sb.append(i2);
            sb.append(", manufacture ");
            sb.append(str);
            sb.append(")");
            fn6Var.d(tn7Var, "DevicePerformanceClass", sb.toString(), null);
        }
        vf4.b = vf4Var;
        return vf4Var;
    }

    public static kre E(int i2, cre... creVarArr) {
        kre kreVar = new kre();
        for (cre creVar : creVarArr) {
            if (creVar != null) {
                kreVar.T(creVar);
            }
        }
        kreVar.W(i2);
        return kreVar;
    }

    public static void F(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        try {
            context.startActivity(intent);
            udd.q("swb", "openExternalBrowser: flagActivityNoHistory = false");
        } catch (ActivityNotFoundException e2) {
            a06.H(0, context, context.getString(cic.v));
            udd.s("swb", "openWebLink: " + e2.getMessage(), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c5 A[EDGE_INSN: B:202:0x02c5->B:137:0x02c5 BREAK  A[LOOP:3: B:120:0x0292->B:203:0x0292]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0114 A[Catch: Exception -> 0x015c, TryCatch #2 {Exception -> 0x015c, blocks: (B:9:0x0029, B:11:0x0035, B:14:0x005d, B:18:0x0072, B:20:0x0081, B:35:0x00d1, B:37:0x00d7, B:39:0x00e7, B:46:0x00fc, B:48:0x0102, B:67:0x0143, B:54:0x0114, B:56:0x011a, B:58:0x0126, B:63:0x0137, B:21:0x0086, B:22:0x0091, B:24:0x0097, B:26:0x00a9, B:30:0x00c0, B:31:0x00c5, B:33:0x00cb), top: B:173:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void G(android.content.Context r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swb.G(android.content.Context, java.lang.String):void");
    }

    public static final GradientDrawable H(Integer num, Integer num2, Integer num3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(num.intValue());
        if (num2 != null && num3 != null) {
            gradientDrawable.setStroke(num3.intValue(), num2.intValue());
        }
        return gradientDrawable;
    }

    public static void I(Context context, String str) {
        if (context != null) {
            ((o2a) vl.b()).b().g("MESSAGE_LINK_OPEN", MediaStreamTrack.VIDEO_TRACK_KIND);
            G(context, str);
        } else {
            udd.r("swb", "playVideoLink: can't play " + str + " on a null context");
        }
    }

    public static int J(InputStream inputStream, byte[] bArr, int i2) {
        inputStream.getClass();
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        return i3;
    }

    public static void K(cre creVar, List list, ArrayList arrayList) {
        ArrayList arrayList2;
        int i2 = 0;
        if (creVar instanceof kre) {
            kre kreVar = (kre) creVar;
            int size = kreVar.V0.size();
            while (i2 < size) {
                K(kreVar.U(i2), list, arrayList);
                i2++;
            }
            return;
        }
        ArrayList arrayList3 = creVar.X;
        if ((!(arrayList3 == null || arrayList3.isEmpty())) || (arrayList2 = creVar.Y) == null || arrayList2.size() != list.size() || !arrayList2.containsAll(list)) {
            return;
        }
        int size2 = arrayList == null ? 0 : arrayList.size();
        while (i2 < size2) {
            creVar.c((View) arrayList.get(i2));
            i2++;
        }
        for (int size3 = list.size() - 1; size3 >= 0; size3--) {
            creVar.F((View) list.get(size3));
        }
    }

    public static final GradientDrawable L(Integer num, Integer num2, Integer num3, int i2) {
        float f2 = i2;
        float[] fArr = new float[8];
        for (int i3 = 0; i3 < 8; i3++) {
            fArr[i3] = f2;
        }
        return M(num, num2, num3, fArr);
    }

    public static final GradientDrawable M(Integer num, Integer num2, Integer num3, float[] fArr) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadii(fArr);
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        if (num2 != null && num3 != null) {
            gradientDrawable.setStroke(num3.intValue(), num2.intValue());
        }
        return gradientDrawable;
    }

    public static void N(b bVar, File file, mg5 mg5Var) {
        try {
            Uri uriF = mg5Var.f(bVar, file);
            stf stfVar = new stf(bVar);
            ((Intent) stfVar.b).setType("image/*");
            stfVar.K(uriF);
            stfVar.L(null);
            stfVar.M();
        } catch (Exception e2) {
            udd.s("swb", "sharePhoto error", e2);
        }
    }

    public static void O(Context context, String str) {
        try {
            stf stfVar = new stf(context);
            ((Intent) stfVar.b).setType(HTTP.PLAIN_TEXT_TYPE);
            stfVar.L(str);
            stfVar.M();
        } catch (Exception e2) {
            udd.s("swb", "shareText error", e2);
        }
    }

    public static void P(Context context, File file, mg5 mg5Var) {
        try {
            Uri uriF = mg5Var.f(context, file);
            stf stfVar = new stf(context);
            ((Intent) stfVar.b).setType("video/*");
            stfVar.K(uriF);
            stfVar.L(null);
            stfVar.M();
        } catch (Exception e2) {
            udd.s("swb", "shareVideo error", e2);
        }
    }

    public static final StateListDrawable Q(GradientDrawable gradientDrawable, GradientDrawable gradientDrawable2, GradientDrawable gradientDrawable3) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (gradientDrawable2 != null) {
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
            stateListDrawable.addState(new int[]{R.attr.state_focused}, gradientDrawable2);
            stateListDrawable.addState(new int[]{R.attr.state_activated}, gradientDrawable2);
        }
        if (gradientDrawable3 != null) {
            stateListDrawable.addState(new int[]{-16842910}, gradientDrawable3);
        }
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    public static ta8 R(MediaRoute2Info mediaRoute2Info) {
        if (mediaRoute2Info == null) {
            return null;
        }
        ul7 ul7Var = new ul7(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString());
        int connectionState = mediaRoute2Info.getConnectionState();
        Bundle bundle = (Bundle) ul7Var.a;
        bundle.putInt("connectionState", connectionState);
        bundle.putInt("volumeHandling", mediaRoute2Info.getVolumeHandling());
        bundle.putInt("volumeMax", mediaRoute2Info.getVolumeMax());
        bundle.putInt("volume", mediaRoute2Info.getVolume());
        Bundle extras = mediaRoute2Info.getExtras();
        if (extras == null) {
            bundle.putBundle("extras", null);
        } else {
            bundle.putBundle("extras", new Bundle(extras));
        }
        bundle.putBoolean("enabled", true);
        bundle.putBoolean("canDisconnect", false);
        CharSequence description = mediaRoute2Info.getDescription();
        if (description != null) {
            bundle.putString("status", description.toString());
        }
        Uri iconUri = mediaRoute2Info.getIconUri();
        if (iconUri != null) {
            bundle.putString("iconUri", iconUri.toString());
        }
        Bundle extras2 = mediaRoute2Info.getExtras();
        if (extras2 == null || !extras2.containsKey("androidx.mediarouter.media.KEY_EXTRAS") || !extras2.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") || !extras2.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
            return null;
        }
        Bundle bundle2 = extras2.getBundle("androidx.mediarouter.media.KEY_EXTRAS");
        if (bundle2 == null) {
            bundle.putBundle("extras", null);
        } else {
            bundle.putBundle("extras", new Bundle(bundle2));
        }
        bundle.putInt("deviceType", extras2.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0));
        bundle.putInt("playbackType", extras2.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
        ArrayList parcelableArrayList = extras2.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
        if (parcelableArrayList != null) {
            ul7Var.j(parcelableArrayList);
        }
        return ul7Var.o();
    }

    public static String S(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i3 >= length) {
                break;
            }
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
                    sb.append(name);
                    sb.append("@");
                    sb.append(hexString);
                    String string2 = sb.toString();
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string2), (Throwable) e2);
                    String name2 = e2.getClass().getName();
                    StringBuilder sb2 = new StringBuilder(name2.length() + string2.length() + 8 + 1);
                    sb2.append("<");
                    sb2.append(string2);
                    sb2.append(" threw ");
                    sb2.append(name2);
                    sb2.append(">");
                    string = sb2.toString();
                }
            }
            objArr[i3] = string;
            i3++;
        }
        StringBuilder sb3 = new StringBuilder(str.length() + (length * 16));
        int i4 = 0;
        while (true) {
            length2 = objArr.length;
            if (i2 >= length2 || (iIndexOf = str.indexOf("%s", i4)) == -1) {
                break;
            }
            sb3.append((CharSequence) str, i4, iIndexOf);
            sb3.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb3.append((CharSequence) str, i4, str.length());
        if (i2 < length2) {
            sb3.append(" [");
            sb3.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb3.append(", ");
                sb3.append(objArr[i5]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    public static void a(ch7 ch7Var, h36 h36Var, Executor executor) {
        ch7Var.c(new p36(ch7Var, 0, h36Var), executor);
    }

    public static void b(cre creVar, ArrayList arrayList) {
        if (creVar == null) {
            return;
        }
        int i2 = 0;
        if (creVar instanceof kre) {
            kre kreVar = (kre) creVar;
            int size = kreVar.V0.size();
            while (i2 < size) {
                b(kreVar.U(i2), arrayList);
                i2++;
            }
            return;
        }
        ArrayList arrayList2 = creVar.X;
        if (!(arrayList2 == null || arrayList2.isEmpty())) {
            return;
        }
        ArrayList arrayList3 = creVar.Y;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            int size2 = arrayList.size();
            while (i2 < size2) {
                creVar.c((View) arrayList.get(i2));
                i2++;
            }
        }
    }

    public static final RippleDrawable c(int i2, int i3, int i4, int i5) {
        float[] fArr = new float[8];
        Arrays.fill(fArr, i5);
        return new RippleDrawable(ColorStateList.valueOf(i3), Q(M(Integer.valueOf(i2), null, null, fArr), null, M(Integer.valueOf(i4), null, null, fArr)), M(-65536, null, null, fArr));
    }

    public static void d(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static void e(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void f(String str, boolean z) throws ParserException {
        if (!z) {
            throw ParserException.a(null, str);
        }
    }

    public static void g(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void h(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void i(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static boolean j(String str) {
        HashMap map = wr3.c;
        sr3 sr3Var = (sr3) map.get(str);
        if (sr3Var == null) {
            return false;
        }
        sr3Var.a.a();
        map.remove(str);
        return true;
    }

    public static final boolean k(long j, List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yx2 yx2Var = (yx2) it.next();
            if (yx2Var.a() <= j && j <= yx2Var.b()) {
                return true;
            }
        }
        return false;
    }

    public static hld l(String str, UnsatisfiedLinkError unsatisfiedLinkError) {
        hld hldVar;
        if (unsatisfiedLinkError.getMessage() == null || !unsatisfiedLinkError.getMessage().contains("ELF")) {
            Matcher matcher = Pattern.compile("\\P{ASCII}+").matcher(str);
            if (matcher.find()) {
                matcher.group();
                hldVar = new fld(str, "corrupted lib name: " + unsatisfiedLinkError.toString());
            } else {
                hldVar = new hld(str, unsatisfiedLinkError.toString());
            }
        } else {
            hldVar = new fld(str, unsatisfiedLinkError.toString());
        }
        hldVar.initCause(unsatisfiedLinkError);
        return hldVar;
    }

    public static final yx2 m(long j, List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            yx2 yx2Var = (yx2) next;
            if (yx2Var.a() <= j && j <= yx2Var.b()) {
                break;
            }
        }
        return (yx2) next;
    }

    public static final yx2 n(long j, List list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((yx2) obj2).a() > j) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long jB = ((yx2) next).b();
                do {
                    Object next2 = it.next();
                    long jB2 = ((yx2) next2).b();
                    if (jB > jB2) {
                        next = next2;
                        jB = jB2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (yx2) obj;
    }

    public static final yx2 o(long j, List list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((yx2) obj2).b() < j) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                long jB = ((yx2) next).b();
                do {
                    Object next2 = it.next();
                    long jB2 = ((yx2) next2).b();
                    if (jB < jB2) {
                        next = next2;
                        jB = jB2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (yx2) obj;
    }

    public static View p(View view, String str) {
        WeakHashMap weakHashMap = eaf.a;
        if (str.equals(t9f.k(view))) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewP = p(viewGroup.getChildAt(i2), str);
            if (viewP != null) {
                return viewP;
            }
        }
        return null;
    }

    public static void q(yr yrVar, View view) {
        if (view.getVisibility() == 0) {
            WeakHashMap weakHashMap = eaf.a;
            String strK = t9f.k(view);
            if (strK != null) {
                yrVar.put(strK, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    q(yrVar, viewGroup.getChildAt(i2));
                }
            }
        }
    }

    public static final void r(ViewPager2 viewPager2) {
        RecyclerView recyclerView = (RecyclerView) myc.O(myc.L(new es(8, viewPager2), x51.D0));
        if (recyclerView != null) {
            recyclerView.setId(qhc.U0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0004, code lost:
    
        r1 = r4.getString("ControllerChangeHandler.className");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.wr3 s(android.os.Bundle r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "ControllerChangeHandler.className"
            java.lang.String r1 = r4.getString(r1)
            if (r1 != 0) goto Ld
            return r0
        Ld:
            java.lang.String r2 = "ControllerChangeHandler.savedState"
            android.os.Bundle r4 = r4.getBundle(r2)
            if (r4 != 0) goto L16
            return r0
        L16:
            r2 = 1
            java.lang.Class r2 = defpackage.udd.l(r1, r2)     // Catch: java.lang.Exception -> L22
            if (r2 == 0) goto L24
            java.lang.Object r1 = r2.newInstance()     // Catch: java.lang.Exception -> L22
            goto L25
        L22:
            r4 = move-exception
            goto L2e
        L24:
            r1 = r0
        L25:
            wr3 r1 = (defpackage.wr3) r1
            if (r1 == 0) goto L2d
            r1.h(r4)
            r0 = r1
        L2d:
            return r0
        L2e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r2 = "An exception occurred while creating a new instance of "
            java.lang.String r3 = ". "
            java.lang.StringBuilder r1 = defpackage.hr1.m(r2, r1, r3)
            java.lang.String r4 = r4.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swb.s(android.os.Bundle):wr3");
    }

    public static vhb t(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return vhb.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return vhb.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return vhb.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return vhb.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return vhb.SPDY_3;
        }
        if (str.equals("quic")) {
            return vhb.QUIC;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    public static Object u(Future future) {
        Object obj;
        if (!future.isDone()) {
            throw new IllegalStateException(n06.x("Future was expected to be done: %s", future));
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static Field v() throws NoSuchFieldException, SecurityException {
        if (e == null) {
            Field declaredField = Location.class.getDeclaredField("mFieldsMask");
            e = declaredField;
            declaredField.setAccessible(true);
        }
        return e;
    }

    public static int w() throws NoSuchFieldException, SecurityException {
        if (g == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
            declaredField.setAccessible(true);
            g = Integer.valueOf(declaredField.getInt(null));
        }
        return g.intValue();
    }

    public static int x() throws NoSuchFieldException, SecurityException {
        if (f == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
            declaredField.setAccessible(true);
            f = Integer.valueOf(declaredField.getInt(null));
        }
        return f.intValue();
    }

    public static int y() throws NoSuchFieldException, SecurityException {
        if (h == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
            declaredField.setAccessible(true);
            h = Integer.valueOf(declaredField.getInt(null));
        }
        return h.intValue();
    }

    public static ArrayList z(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoI = d4.i(it.next());
            if (mediaRoute2InfoI != null) {
                arrayList.add(mediaRoute2InfoI.getId());
            }
        }
        return arrayList;
    }
}
