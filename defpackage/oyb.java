package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.LabeledIntent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.animation.BaseInterpolator;
import androidx.media3.common.ParserException;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.regex.Matcher;
import java.util.zip.GZIPOutputStream;
import kotlin.NoWhenBranchMatchedException;
import org.apache.http.cookie.ClientCookie;
import org.apache.http.protocol.HTTP;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.tamtam.themes.IncorrectThemeVersionException;
import ru.ok.tamtam.themes.ParseThemeJsonException;

/* loaded from: classes.dex */
public abstract class oyb {
    public static final gk9 a = new gk9(10);
    public static final int[][] b = {new int[]{-46922, -30155}, new int[]{-14019, -31958}, new int[]{-15408683, -16529630}, new int[]{-16197645, -11298561}, new int[]{-4220929, -11374849}};
    public static Boolean c = null;
    public static Boolean d = null;
    public static Boolean e = null;
    public static Boolean f = null;
    public static final String g = "oyb";
    public static jk9 h;

    public static lg8 A(String str) {
        Matcher matcher = lg8.d.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + str + '\"').toString());
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        matcher.group(2).toLowerCase(locale);
        ArrayList arrayList = new ArrayList();
        Matcher matcher2 = lg8.e.matcher(str);
        int iEnd = matcher.end();
        while (iEnd < str.length()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(iEnd) + "\" for: \"" + str + '\"').toString());
            }
            String strGroup2 = matcher2.group(1);
            if (strGroup2 == null) {
                iEnd = matcher2.end();
            } else {
                String strGroup3 = matcher2.group(2);
                if (strGroup3 == null) {
                    strGroup3 = matcher2.group(3);
                } else if (p0e.Q(strGroup3, "'", false) && strGroup3.endsWith("'") && strGroup3.length() > 2) {
                    strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                }
                arrayList.add(strGroup2);
                arrayList.add(strGroup3);
                iEnd = matcher2.end();
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return new lg8(str, lowerCase, (String[]) array);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public static final void B(int i, int i2, int i3, int i4, int[] iArr) {
        if (iArr.length <= 1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        float f2 = i4;
        float f3 = i3;
        int i5 = (int) ((f2 / f3) * i);
        if (1 > i2 || i2 >= i5) {
            i2 = i5;
        } else {
            i = (int) ((f3 / f2) * i2);
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    public static final long C(i22 i22Var) {
        vo8 vo8Var;
        long jM = i22Var.m();
        xm8 xm8Var = i22Var.c;
        long j = (xm8Var == null || (vo8Var = xm8Var.a) == null) ? Long.MAX_VALUE : vo8Var.o;
        return jM > j ? j : jM;
    }

    public static Intent D(Context context, Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        Object obj = null;
        if (listQueryIntentActivities.isEmpty()) {
            return null;
        }
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        for (Object obj2 : listQueryIntentActivities) {
            String str = ((ResolveInfo) obj2).activityInfo.packageName;
            if (hhd.f(str, "org.telegram.messenger") || hhd.f(str, "org.telegram.messenger.beta") || hhd.f(str, "org.telegram.messenger.web")) {
                obj = obj2;
                break;
            }
        }
        ResolveInfo resolveInfo = (ResolveInfo) obj;
        if (resolveInfo != null) {
            Intent intent2 = (Intent) intent.clone();
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.addFlags(268435456);
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new LabeledIntent[]{new LabeledIntent(intent2, resolveInfo.activityInfo.packageName, resolveInfo.labelRes, resolveInfo.icon)});
        }
        return intentCreateChooser;
    }

    public static Intent E(Context context, boolean z) {
        if (!z) {
            return new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT", Uri.fromParts("package", context.getPackageName(), null));
        }
        Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
        intent.setPackage("com.miui.securitycenter");
        intent.putExtra("extra_package_uid", Process.myUid());
        intent.putExtra("extra_pkgname", context.getPackageName());
        return intent;
    }

    public static boolean F(Iterable iterable, Comparator comparator) {
        Object objComparator;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            objComparator = ((SortedSet) iterable).comparator();
            if (objComparator == null) {
                objComparator = og9.a;
            }
        } else {
            if (!(iterable instanceof sld)) {
                return false;
            }
            objComparator = ((lt6) ((sld) iterable)).o;
        }
        return comparator.equals(objComparator);
    }

    public static void G(Context context) {
        Context applicationContext;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (udd.B(context).getBoolean("proxy_notification_initialized", false)) {
            return;
        }
        try {
            applicationContext = context.getApplicationContext();
            packageManager = applicationContext.getPackageManager();
        } catch (PackageManager.NameNotFoundException unused) {
        }
        boolean z = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) ? true : applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        new vr2(context, z, new vde(), 3).run();
    }

    public static void H(i62 i62Var, long j, md4 md4Var) {
        if (((h62) x(j, i62Var.d(md4Var)).b) == null) {
            i62Var.a(new h62(j, j), md4Var);
        }
    }

    public static boolean I(long j, h62 h62Var) {
        return h62Var != null && h62Var.a <= j && j <= h62Var.b;
    }

    public static boolean J(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (c == null) {
            c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        c.booleanValue();
        if (d == null) {
            d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return d.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    public static void K(ArrayList arrayList) {
        Iterator it;
        if (arrayList.size() <= 1) {
            return;
        }
        ArrayList arrayList2 = null;
        boolean z = true;
        for (int i = 1; z && arrayList.size() > i; i = 1) {
            Iterator it2 = arrayList.iterator();
            boolean z2 = false;
            while (it2.hasNext()) {
                h62 h62Var = (h62) it2.next();
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                } else {
                    arrayList2.clear();
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        it = it2;
                        break;
                    }
                    h62 h62Var2 = (h62) it3.next();
                    if (h62Var != h62Var2) {
                        long j = h62Var.a;
                        long j2 = h62Var2.a;
                        long j3 = h62Var.b;
                        it = it2;
                        long j4 = h62Var2.b;
                        if ((j >= j2 && j <= j4) || (j3 >= j2 && j3 <= j4)) {
                            h62 h62Var3 = new h62(Math.min(j, j2), Math.max(j3, j4));
                            arrayList2.add(h62Var);
                            arrayList2.add(h62Var2);
                            arrayList.add(h62Var3);
                            z2 = true;
                        }
                        if (z2) {
                            break;
                        } else {
                            it2 = it;
                        }
                    }
                }
                arrayList.removeAll(arrayList2);
                if (z2) {
                    break;
                } else {
                    it2 = it;
                }
            }
            z = z2;
        }
        Collections.sort(arrayList, new yz(16));
    }

    public static Integer L(JSONObject jSONObject, String str, Integer num) {
        String strOptString = jSONObject.optString(str);
        if (strOptString == null || strOptString.length() == 0) {
            return num;
        }
        try {
            if (strOptString.length() == 7) {
                strOptString = "#FF".concat(h0e.k0(strOptString, "#"));
            }
            return Integer.valueOf(Color.parseColor(strOptString));
        } catch (Throwable th) {
            throw new RuntimeException("TamThemeFactory/optColor: error while parse color by key ".concat(str), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long M(int r13, java.lang.String r14) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oyb.M(int, java.lang.String):long");
    }

    public static String N(h62 h62Var) {
        if (h62Var == null) {
            return null;
        }
        Date date = new Date(h62Var.a);
        Date date2 = new Date(h62Var.b);
        return String.format(Locale.ENGLISH, "time[%tF %tT %tL - %tF %tT %tL], millis[%d - %d]", date, date, date, date2, date2, date2, Long.valueOf(date.getTime()), Long.valueOf(date2.getTime()));
    }

    public static String O(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        if (arrayList == null || arrayList.size() <= 0) {
            sb.append("chunks count=0");
        } else {
            sb.append("chunks count=");
            sb.append(arrayList.size());
            sb.append(": ");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(N((h62) it.next()));
                sb.append(", ");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public static final byte[] P(File file) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            p(fileInputStream, gZIPOutputStream, 8192);
            urd.l(fileInputStream, null);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } finally {
        }
    }

    public static void Q(Context context, Uri uri, String str) {
        Object kccVar;
        try {
            stf stfVar = new stf(context);
            ((Intent) stfVar.b).setType(str);
            stfVar.K(uri);
            stfVar.M();
            kccVar = jue.a;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(g, "shareMedia: failed", thA);
        }
    }

    public static void R(Context context, CharSequence charSequence) {
        Object kccVar;
        try {
            stf stfVar = new stf(context);
            ((Intent) stfVar.b).setType(HTTP.PLAIN_TEXT_TYPE);
            stfVar.L(charSequence);
            Intent intentD = D(context, stfVar.v());
            if (intentD != null) {
                context.startActivity(intentD);
                kccVar = jue.a;
            } else {
                kccVar = null;
            }
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        Throwable thA = mcc.a(kccVar);
        if (thA != null) {
            udd.s(g, "showInviteDialog error", thA);
        }
    }

    public static final int[] a(pda pdaVar) {
        int iOrdinal = pdaVar.g().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return new int[]{r1g.G(-1, 0.2f), 0};
            }
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return new int[]{r1g.G(-1, 0.5f), 0};
    }

    public static void b(String str, Throwable th) {
        String strReplace;
        if (th != null) {
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    strReplace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                    break;
                } else {
                    if (cause instanceof UnknownHostException) {
                        strReplace = "UnknownHostException (no network)";
                        break;
                    }
                    cause = cause.getCause();
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return;
        }
        String strValueOf = String.valueOf(str);
        new StringBuilder(me4.e(strValueOf.length() + 4, strReplace.replace("\n", "\n  ")));
    }

    public static void c(Object obj, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void d(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void e(String str, boolean z) throws ParserException {
        if (!z) {
            throw ParserException.a(null, str);
        }
    }

    public static void f(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void g(Object obj) {
        obj.getClass();
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            StringBuilder sbK = hr1.k(j, "size=", " offset=");
            sbK.append(j2);
            sbK.append(" byteCount=");
            sbK.append(j3);
            throw new ArrayIndexOutOfBoundsException(sbK.toString());
        }
    }

    public static void j(Object obj, boolean z) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void k(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void l(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static void m(Object obj, String str) {
        if (obj == null) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static ArrayList n(i62 i62Var, long j, md4 md4Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = i62Var.d(md4Var).iterator();
        while (it.hasNext()) {
            h62 h62Var = (h62) it.next();
            if (h62Var.b >= j) {
                if (h62Var.a > j) {
                    arrayList.add(h62Var);
                } else if (I(j, h62Var)) {
                    long j2 = 1 + j;
                    long j3 = h62Var.b;
                    if (j2 <= j3) {
                        if (j2 == -1) {
                            udd.S("Chunk.Builder", "", new IllegalStateException("start time is -1"));
                        }
                        if (j3 == -1) {
                            udd.S("Chunk.Builder", "", new IllegalStateException("end time is -1"));
                        }
                        arrayList.add(new h62(j2, j3));
                    }
                }
            }
        }
        return arrayList;
    }

    public static int o(JSONObject jSONObject, String str, int i) {
        String strOptString = jSONObject.optString(str);
        if (strOptString == null || strOptString.length() == 0) {
            return i;
        }
        try {
            if (strOptString.length() == 7) {
                strOptString = "#FF".concat(h0e.k0(strOptString, "#"));
            }
            return Color.parseColor(strOptString);
        } catch (Throwable th) {
            throw new RuntimeException("TamThemeFactory/color: error while parse color by key ".concat(str), th);
        }
    }

    public static final long p(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static wce r(String str, String str2) {
        String str3;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt(ClientCookie.VERSION_ATTR);
            if (i > 1) {
                throw new IncorrectThemeVersionException();
            }
            boolean z = jSONObject.getBoolean("night");
            wce wceVar = z ? ck9.e0 : db4.e0;
            JSONObject jSONObject2 = jSONObject.getJSONObject("colors");
            String string = jSONObject.getString("title");
            k33 k33Var = new k33(o(jSONObject2, "accent", wceVar.k), o(jSONObject2, "accentText", wceVar.l), o(jSONObject2, "background", wceVar.m), o(jSONObject2, "bubbleBorder", wceVar.p), o(jSONObject2, "bubbleBorderHighLight", wceVar.n), o(jSONObject2, "bubbleClickableBackground", wceVar.o), o(jSONObject2, "bubbleControlBackground", wceVar.q), o(jSONObject2, "bubbleControlsText", wceVar.s), o(jSONObject2, "bubbleDecoratorBackground", wceVar.r), o(jSONObject2, "bubbleDecoratorText", wceVar.t), o(jSONObject2, "bubbleOuterBorder", wceVar.u), o(jSONObject2, "bubbleSecondaryText", wceVar.v), o(jSONObject2, "buttonTint", wceVar.w), o(jSONObject2, "chatBackground", wceVar.x), o(jSONObject2, "destructive", wceVar.y), o(jSONObject2, "lightBadgeBackground", wceVar.z), o(jSONObject2, "highlightBackground", wceVar.A), o(jSONObject2, "incomingBubbleBackground", wceVar.B), o(jSONObject2, "incomingBubbleBackgroundHighlighted", wceVar.C), o(jSONObject2, "outgoingBubbleBackground", wceVar.D), o(jSONObject2, "outgoingBubbleBackgroundHighlighted", wceVar.E), o(jSONObject2, "primaryText", wceVar.F), o(jSONObject2, "profileBackground", wceVar.G), o(jSONObject2, "secondaryBackground", wceVar.H), o(jSONObject2, "secondaryButton", wceVar.I), o(jSONObject2, "secondaryText", wceVar.J), o(jSONObject2, "separatorBackground", wceVar.K), o(jSONObject2, "statusBarBackground", wceVar.L), o(jSONObject2, "tertiaryText", wceVar.M), o(jSONObject2, "toolBarBackground", wceVar.N), o(jSONObject2, "unreadBackground", wceVar.O), o(jSONObject2, "unreadBackgroundMuted", wceVar.P), o(jSONObject2, "unreadText", wceVar.Q), o(jSONObject2, "callAccent", wceVar.R), o(jSONObject2, "callBackground", wceVar.S), o(jSONObject2, "callControl", wceVar.T), o(jSONObject2, "groupCallBackground", wceVar.U), L(jSONObject2, "switchThumb", wceVar.V), L(jSONObject2, "switchThumbChecked", wceVar.W), L(jSONObject2, "switchTrack", wceVar.X), L(jSONObject2, "switchTrackChecked", wceVar.Y), L(jSONObject2, "switchTint", wceVar.Z));
            String string2 = jSONObject.getString("author");
            if (str2 == null) {
                str3 = string + ".ttstyle";
            } else {
                str3 = str2;
            }
            return new wce(string, string2, z, i, str3, k33Var, kk9.o, kk9.c);
        } catch (JSONException e2) {
            throw new ParseThemeJsonException(e2);
        }
    }

    public static ObjectAnimator s(View view, mre mreVar, int i, int i2, float f2, float f3, float f4, float f5, BaseInterpolator baseInterpolator, cre creVar) {
        float f6;
        float f7;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) mreVar.b.getTag(job.transition_position)) != null) {
            f6 = (r7[0] - i) + translationX;
            f7 = (r7[1] - i2) + translationY;
        } else {
            f6 = f2;
            f7 = f3;
        }
        view.setTranslationX(f6);
        view.setTranslationY(f7);
        if (f6 == f4 && f7 == f5) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f6, f4), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f7, f5));
        nre nreVar = new nre(view, mreVar.b, translationX, translationY);
        creVar.a(nreVar);
        objectAnimatorOfPropertyValuesHolder.addListener(nreVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(baseInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static int t(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && '9' >= cCharAt) || (('a' <= cCharAt && 'z' >= cCharAt) || (('A' <= cCharAt && 'Z' >= cCharAt) || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static void u(IllegalArgumentException illegalArgumentException) {
        b("", illegalArgumentException);
    }

    public static ArrayList v(List list, List list2, long j, int i, long j2, int i2, long j3) {
        ArrayList arrayList = new ArrayList(list);
        if (list2.size() > 0) {
            ym8 ym8Var = (ym8) list2.get(0);
            ym8 ym8Var2 = (ym8) list2.get(list2.size() - 1);
            nd4 nd4Var = ym8Var.H0;
            long j4 = nd4Var != null ? nd4Var.a : ym8Var.b;
            nd4 nd4Var2 = ym8Var2.H0;
            long jMin = nd4Var2 != null ? nd4Var2.a : ym8Var2.b;
            if (i > 0 && i2 > 0) {
                if (j2 <= 0) {
                    j2 = Math.min(j, j4);
                } else if (j4 < j) {
                    j2 = j2 > 0 ? Math.max(j2, j4) : j4;
                }
                if (j3 > 0) {
                    if (jMin <= j) {
                        if (j3 <= 0) {
                        }
                        j = j3;
                    } else if (j3 > 0) {
                        jMin = Math.min(j3, jMin);
                    }
                    j3 = jMin;
                    j = j3;
                } else {
                    j = Math.max(j, jMin);
                }
            } else if (i2 > 0) {
                if (jMin <= j) {
                    if (j3 <= 0) {
                    }
                } else if (j3 > 0) {
                    jMin = Math.min(j3, jMin);
                }
                j3 = jMin;
            } else {
                if (i <= 0) {
                    return arrayList;
                }
                if (j4 < j) {
                    j2 = j2 > 0 ? Math.max(j2, j4) : j4;
                }
            }
            j3 = j;
            j = j2;
        } else {
            if (j2 <= 0) {
                j2 = j;
            }
            if (j3 > 0) {
                j = j3;
            }
            j3 = j;
            j = j2;
        }
        if (j == -1) {
            udd.S("Chunk.Builder", "", new IllegalStateException("start time is -1"));
        }
        if (j3 == -1) {
            udd.S("Chunk.Builder", "", new IllegalStateException("end time is -1"));
        }
        arrayList.add(new h62(j, j3));
        K(arrayList);
        return arrayList;
    }

    public static boolean w(i62 i62Var, long j, long j2, md4 md4Var) {
        wia wiaVarX = x(j, i62Var.d(md4Var));
        Object obj = wiaVarX.b;
        if (obj == null) {
            return false;
        }
        p7 p7VarC = ((h62) obj).c();
        p7VarC.b(j2);
        i62Var.d(md4Var).remove(((Integer) wiaVarX.a).intValue());
        i62.e(md4Var);
        i62Var.a(p7VarC.a(), md4Var);
        return true;
    }

    public static wia x(long j, ArrayList arrayList) {
        h62 h62Var;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                h62Var = null;
                i = -1;
                break;
            }
            h62Var = (h62) arrayList.get(i);
            long j2 = h62Var.a;
            long j3 = h62Var.b;
            if (j2 != j3) {
                if (j >= j2 && j <= j3) {
                    break;
                }
                i++;
            } else {
                if (j == j2) {
                    break;
                }
                i++;
            }
        }
        return new wia(Integer.valueOf(i), h62Var);
    }

    public static h62 y(long j, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        h62 h62Var = null;
        while (it.hasNext()) {
            h62 h62Var2 = (h62) it.next();
            long j2 = h62Var2.b;
            if (j2 < j && (h62Var == null || j2 > h62Var.b)) {
                h62Var = h62Var2;
            }
        }
        return h62Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.wia z(java.util.ArrayList r8) {
        /*
            r0 = 0
            r1 = -1
            r2 = 0
        L3:
            int r3 = r8.size()
            if (r2 >= r3) goto L1f
            java.lang.Object r3 = r8.get(r2)
            h62 r3 = (defpackage.h62) r3
            if (r0 != 0) goto L12
            goto L1a
        L12:
            long r4 = r3.b
            long r6 = r0.b
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 > 0) goto L1c
        L1a:
            r1 = r2
            r0 = r3
        L1c:
            int r2 = r2 + 1
            goto L3
        L1f:
            wia r8 = new wia
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r8.<init>(r1, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oyb.z(java.util.ArrayList):wia");
    }
}
