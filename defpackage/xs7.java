package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Xml;
import android.view.View;
import com.facebook.animated.gif.GifImage;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.QueueOverflowException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;
import one.me.sdk.richvector.VectorPath;
import org.apache.http.HttpStatus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.RTCStats;
import org.xmlpull.v1.XmlPullParserException;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes.dex */
public abstract class xs7 {
    public static volatile of3 A;
    public static volatile j26 B;
    public static volatile j26 C;
    public static volatile j26 D;
    public static volatile Handler a;
    public static SimpleDateFormat b;
    public static SimpleDateFormat d;
    public static SimpleDateFormat f;
    public static SimpleDateFormat h;
    public static SimpleDateFormat j;
    public static SimpleDateFormat l;
    public static SimpleDateFormat n;
    public static SimpleDateFormat q;
    public static SimpleDateFormat r;
    public static Boolean s;
    public static SimpleDateFormat u;
    public static final /* synthetic */ int y = 0;
    public static volatile String z;
    public static final Object c = new Object();
    public static final Object e = new Object();
    public static final Object g = new Object();
    public static final Object i = new Object();
    public static final Object k = new Object();
    public static final Object m = new Object();
    public static final Object o = new Object();
    public static final Object p = new Object();
    public static final Object t = new Object();
    public static final Object v = new Object();
    public static final String[] w = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    public static final int[] x = {R.attr.stateListAnimator};

    public static final ac7 A(nc7 nc7Var) {
        ac7 ac7Var;
        pc7 pc7VarR = nc7Var.R();
        loop0: while (true) {
            AtomicReference atomicReference = pc7VarR.a;
            ac7Var = (ac7) atomicReference.get();
            if (ac7Var == null) {
                n3e n3eVarC = x87.c();
                ha4 ha4Var = oi4.a;
                ac7Var = new ac7(pc7VarR, n3eVarC.plus(MainDispatcherLoader.dispatcher.getImmediate()));
                while (!atomicReference.compareAndSet(null, ac7Var)) {
                    if (atomicReference.get() != null) {
                        break;
                    }
                }
                ha4 ha4Var2 = oi4.a;
                E(ac7Var, MainDispatcherLoader.dispatcher.getImmediate(), null, new zb7(ac7Var, null), 2);
                break loop0;
            }
            break;
        }
        return ac7Var;
    }

    public static final String B() {
        String str = z;
        if (str != null) {
            return str;
        }
        String processName = Application.getProcessName();
        z = processName;
        return processName;
    }

    public static boolean C(l04 l04Var, l04 l04Var2) {
        return l04Var.c.equals(l04Var2.c) && l04Var.b.equals(l04Var2.b) && l04Var.a.equals(l04Var2.a);
    }

    public static final qod D(ou3 ou3Var, hu3 hu3Var, ru3 ru3Var, i26 i26Var) {
        hu3 hu3VarX = xie.x(ou3Var, hu3Var);
        ru3Var.getClass();
        qod aa7Var = ru3Var == ru3.b ? new aa7(hu3VarX, i26Var) : new qod(hu3VarX, true, true);
        aa7Var.start(ru3Var, aa7Var, i26Var);
        return aa7Var;
    }

    public static /* synthetic */ qod E(ou3 ou3Var, hu3 hu3Var, ru3 ru3Var, i26 i26Var, int i2) {
        if ((i2 & 1) != 0) {
            hu3Var = bw4.a;
        }
        if ((i2 & 2) != 0) {
            ru3Var = ru3.a;
        }
        return D(ou3Var, hu3Var, ru3Var, i26Var);
    }

    public static void F(Throwable th) {
        of3 of3Var = A;
        if (th == null) {
            th = i15.b("onError called with a null Throwable.");
        } else if (!(th instanceof OnErrorNotImplementedException) && !(th instanceof MissingBackpressureException) && !(th instanceof QueueOverflowException) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof CompositeException)) {
            th = new UndeliverableException("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th, th);
        }
        if (of3Var != null) {
            try {
                of3Var.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        th.printStackTrace();
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }

    public static int G(byte[] bArr, int i2, int i3, boolean z2) {
        int i4;
        if (z2) {
            i2 += i3 - 1;
            i4 = -1;
        } else {
            i4 = 1;
        }
        int i5 = 0;
        while (true) {
            int i6 = i3 - 1;
            if (i3 <= 0) {
                return i5;
            }
            i5 = (bArr[i2] & 255) | (i5 << 8);
            i2 += i4;
            i3 = i6;
        }
    }

    public static yt5 H(XmlResourceParser xmlResourceParser, Resources resources) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            Q(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), iwb.FontFamily);
        String string = typedArrayObtainAttributes.getString(iwb.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(iwb.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(iwb.FontFamily_fontProviderQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(iwb.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(iwb.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(iwb.FontFamily_fontProviderFetchTimeout, 500);
        String string4 = typedArrayObtainAttributes.getString(iwb.FontFamily_fontProviderSystemFontFamily);
        typedArrayObtainAttributes.recycle();
        if (string != null && string2 != null && string3 != null) {
            while (xmlResourceParser.next() != 3) {
                Q(xmlResourceParser);
            }
            return new bu5(new bd4(string, string2, string3, L(resources, resourceId)), integer, integer2, string4);
        }
        ArrayList arrayList = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == 2) {
                if (xmlResourceParser.getName().equals("font")) {
                    TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), iwb.FontFamilyFont);
                    int i2 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(iwb.FontFamilyFont_fontWeight) ? iwb.FontFamilyFont_fontWeight : iwb.FontFamilyFont_android_fontWeight, HttpStatus.SC_BAD_REQUEST);
                    boolean z2 = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(iwb.FontFamilyFont_fontStyle) ? iwb.FontFamilyFont_fontStyle : iwb.FontFamilyFont_android_fontStyle, 0);
                    int i3 = typedArrayObtainAttributes2.hasValue(iwb.FontFamilyFont_ttcIndex) ? iwb.FontFamilyFont_ttcIndex : iwb.FontFamilyFont_android_ttcIndex;
                    String string5 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(iwb.FontFamilyFont_fontVariationSettings) ? iwb.FontFamilyFont_fontVariationSettings : iwb.FontFamilyFont_android_fontVariationSettings);
                    int i4 = typedArrayObtainAttributes2.getInt(i3, 0);
                    int i5 = typedArrayObtainAttributes2.hasValue(iwb.FontFamilyFont_font) ? iwb.FontFamilyFont_font : iwb.FontFamilyFont_android_font;
                    int resourceId2 = typedArrayObtainAttributes2.getResourceId(i5, 0);
                    String string6 = typedArrayObtainAttributes2.getString(i5);
                    typedArrayObtainAttributes2.recycle();
                    while (xmlResourceParser.next() != 3) {
                        Q(xmlResourceParser);
                    }
                    arrayList.add(new au5(i2, i4, resourceId2, string6, string5, z2));
                } else {
                    Q(xmlResourceParser);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zt5((au5[]) arrayList.toArray(new au5[0]));
    }

    public static nfe I(int i2, yze yzeVar, String str) {
        int iH = yzeVar.h();
        if (yzeVar.h() == 1684108385 && iH >= 22) {
            yzeVar.I(10);
            int iA = yzeVar.A();
            if (iA > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(iA);
                String string = sb.toString();
                int iA2 = yzeVar.A();
                if (iA2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 12);
                    sb2.append(strValueOf);
                    sb2.append("/");
                    sb2.append(iA2);
                    string = sb2.toString();
                }
                return new nfe(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(rx.d(i2));
        if (strValueOf2.length() != 0) {
            "Failed to parse index/count attribute: ".concat(strValueOf2);
        }
        return null;
    }

    public static nfe J(int i2, yze yzeVar, String str) {
        int iH = yzeVar.h();
        if (yzeVar.h() == 1684108385) {
            yzeVar.I(8);
            return new nfe(str, null, yzeVar.r(iH - 16));
        }
        String strValueOf = String.valueOf(rx.d(i2));
        if (strValueOf.length() != 0) {
            "Failed to parse text attribute: ".concat(strValueOf);
        }
        return null;
    }

    public static xo6 K(int i2, String str, yze yzeVar, boolean z2, boolean z3) {
        int iMin;
        yzeVar.I(4);
        if (yzeVar.h() == 1684108385) {
            yzeVar.I(8);
            iMin = yzeVar.v();
        } else {
            iMin = -1;
        }
        if (z3) {
            iMin = Math.min(1, iMin);
        }
        if (iMin >= 0) {
            return z2 ? new nfe(str, null, Integer.toString(iMin)) : new x33("und", str, Integer.toString(iMin));
        }
        String strValueOf = String.valueOf(rx.d(i2));
        if (strValueOf.length() != 0) {
            "Failed to parse uint8 attribute: ".concat(strValueOf);
        }
        return null;
    }

    public static List L(Resources resources, int i2) throws Resources.NotFoundException {
        if (i2 == 0) {
            return Collections.emptyList();
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (xt5.a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static final Object M(hu3 hu3Var, i26 i26Var) throws Throwable {
        t05 t05VarA;
        hu3 hu3VarP;
        Thread threadCurrentThread = Thread.currentThread();
        gu3 gu3Var = cqc.c;
        fr3 fr3Var = (fr3) hu3Var.get(gu3Var);
        bw4 bw4Var = bw4.a;
        if (fr3Var == null) {
            t05VarA = die.a();
            hu3VarP = xie.p(bw4Var, hu3Var.plus(t05VarA), true);
            ha4 ha4Var = oi4.a;
            if (hu3VarP != ha4Var && hu3VarP.get(gu3Var) == null) {
                hu3VarP = hu3VarP.plus(ha4Var);
            }
        } else {
            if (fr3Var instanceof t05) {
            }
            t05VarA = (t05) die.a.get();
            hu3VarP = xie.p(bw4Var, hu3Var, true);
            ha4 ha4Var2 = oi4.a;
            if (hu3VarP != ha4Var2 && hu3VarP.get(gu3Var) == null) {
                hu3VarP = hu3VarP.plus(ha4Var2);
            }
        }
        fo0 fo0Var = new fo0(hu3VarP, threadCurrentThread, t05VarA);
        fo0Var.start(ru3.a, fo0Var, i26Var);
        t05 t05Var = fo0Var.b;
        if (t05Var != null) {
            int i2 = t05.o;
            t05Var.S(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jE0 = t05Var != null ? t05Var.e0() : Long.MAX_VALUE;
                if (fo0Var.isCompleted()) {
                    if (t05Var != null) {
                        int i3 = t05.o;
                        t05Var.d(false);
                    }
                    Object objA = j47.a(fo0Var.getState$kotlinx_coroutines_core());
                    r73 r73Var = objA instanceof r73 ? (r73) objA : null;
                    if (r73Var == null) {
                        return objA;
                    }
                    throw r73Var.a;
                }
                LockSupport.parkNanos(fo0Var, jE0);
            } catch (Throwable th) {
                if (t05Var != null) {
                    int i4 = t05.o;
                    t05Var.d(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        fo0Var.cancelCoroutine(interruptedException);
        throw interruptedException;
    }

    public static void O(View view, float f2) {
        int integer = view.getResources().getInteger(krb.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j2 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, wlb.state_liftable, -wlb.state_lifted}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j2));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f2).setDuration(j2));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    public static final void P(s0f s0fVar, String str, int i2) {
        VectorPath vectorPathFindPath = s0fVar.findPath(str);
        if (vectorPathFindPath != null) {
            vectorPathFindPath.setFillColor(i2);
            s0fVar.invalidatePath();
        }
    }

    public static void Q(XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final int R(int i2) {
        switch (hr1.t(i2)) {
            case 0:
            case 1:
            case 2:
                return 2;
            case 3:
            case 4:
                return 1;
            case 5:
            case 6:
                return 3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static JSONObject S(c9e c9eVar) throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("versionName", c9eVar.a);
        jSONObject.put("versionCode", c9eVar.b);
        jSONObject.put("packageName", c9eVar.c);
        jSONObject.put("environment", c9eVar.d);
        jSONObject.put("buildUuid", c9eVar.e);
        jSONObject.put("sessionUuid", c9eVar.f);
        jSONObject.put("device", c9eVar.g);
        jSONObject.put("deviceId", c9eVar.h);
        jSONObject.put("vendor", c9eVar.i);
        jSONObject.put("osVersion", c9eVar.j);
        jSONObject.put("inBackground", c9eVar.k);
        jSONObject.put("isRooted", c9eVar.l);
        jSONObject.put("properties", new JSONObject((Map<?, ?>) c9eVar.m));
        Set<lk6> set = c9eVar.n;
        if (set == null || set.isEmpty()) {
            jSONArray = null;
        } else {
            jSONArray = new JSONArray();
            for (lk6 lk6Var : set) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("packageName", lk6Var.a);
                jSONObject2.put("versionName", lk6Var.b);
                jSONObject2.put("buildUuid", lk6Var.c);
                jSONObject2.put("environment", lk6Var.d);
                jSONArray.put(jSONObject2);
            }
        }
        jSONObject.put("hostedLibrariesInfo", jSONArray);
        return jSONObject;
    }

    public static final void T(bve bveVar) {
        bveVar.e(sw8.class, new y4(8));
        bveVar.e(yy.class, new y4(9));
        bveVar.e(wn8.class, new y4(10));
        bveVar.e(l3a.class, new y4(11));
        bveVar.e(sya.class, new cl(1));
        bveVar.e(lz.class, new cl(2));
        bveVar.e(v70.class, new cl(3));
        bveVar.c(pf4.class, new g(1));
        bveVar.e(b6f.class, new cl(4));
        bveVar.e(u5f.class, new cl(5));
    }

    public static final Object U(hu3 hu3Var, i26 i26Var, Continuation continuation) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        hu3 context = continuation.getContext();
        hu3 hu3VarPlus = !((Boolean) hu3Var.fold(Boolean.FALSE, new vg0(10))).booleanValue() ? context.plus(hu3Var) : xie.p(context, hu3Var, false);
        lp.m(hu3VarPlus);
        if (hu3VarPlus == context) {
            ScopeCoroutine scopeCoroutine = new ScopeCoroutine(hu3VarPlus, continuation);
            return h2g.D(scopeCoroutine, scopeCoroutine, i26Var);
        }
        cqc cqcVar = cqc.c;
        if (hhd.f(hu3VarPlus.get(cqcVar), context.get(cqcVar))) {
            eue eueVar = new eue(hu3VarPlus, continuation);
            hu3 context2 = eueVar.getContext();
            Object objUpdateThreadContext = ThreadContextKt.updateThreadContext(context2, null);
            try {
                return h2g.D(eueVar, eueVar, i26Var);
            } finally {
                ThreadContextKt.restoreThreadContext(context2, objUpdateThreadContext);
            }
        }
        li4 li4Var = new li4(hu3VarPlus, continuation);
        vx3.K(i26Var, li4Var, li4Var);
        do {
            atomicIntegerFieldUpdater = li4.a;
            int i2 = atomicIntegerFieldUpdater.get(li4Var);
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                Object objA = j47.a(li4Var.getState$kotlinx_coroutines_core());
                if (objA instanceof r73) {
                    throw ((r73) objA).a;
                }
                return objA;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(li4Var, 0, 1));
        return pu3.a;
    }

    public static us0 a(int i2, int i3, int i4) {
        us0 qc3Var;
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if (i2 != -2) {
            if (i2 == -1) {
                if (i3 == 1) {
                    return new qc3(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i2 != 0) {
                return i2 != Integer.MAX_VALUE ? i3 == 1 ? new us0(i2, null) : new qc3(i2, i3, null) : new us0(Integer.MAX_VALUE, null);
            }
            qc3Var = i3 == 1 ? new us0(0, null) : new qc3(1, i3, null);
        } else if (i3 == 1) {
            i02.l.getClass();
            qc3Var = new us0(h02.b, null);
        } else {
            qc3Var = new qc3(1, i3, null);
        }
        return qc3Var;
    }

    public static Object b(RTCStats rTCStats, String str) {
        return rTCStats.getMembers().get(str);
    }

    public static final zc4 c(ou3 ou3Var, hu3 hu3Var, ru3 ru3Var, i26 i26Var) {
        hu3 hu3VarX = xie.x(ou3Var, hu3Var);
        ru3Var.getClass();
        zc4 w97Var = ru3Var == ru3.b ? new w97(hu3VarX, i26Var) : new zc4(hu3VarX, true, true);
        w97Var.start(ru3Var, w97Var, i26Var);
        return w97Var;
    }

    public static /* synthetic */ zc4 d(ou3 ou3Var, ju3 ju3Var, i26 i26Var, int i2) {
        hu3 hu3Var = ju3Var;
        if ((i2 & 1) != 0) {
            hu3Var = bw4.a;
        }
        return c(ou3Var, hu3Var, ru3.a, i26Var);
    }

    public static void e(String str) {
        if (mze.a >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void f(z03 z03Var, o10 o10Var) {
        stf stfVar;
        if (o10Var.f()) {
            File fileL = ((o2a) vl.b()).h().l(o10Var.q);
            if (fileL.exists()) {
                return;
            }
            synchronized (z03Var) {
                stfVar = z03Var.o;
            }
            GifImage gifImage = (GifImage) stfVar.a;
            if (gifImage != null) {
                a10 a10Var = o10Var.b;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(a10Var.c, a10Var.o, Bitmap.Config.ARGB_8888);
                gifImage.d(0).g(a10Var.c, a10Var.o, bitmapCreateBitmap);
                at7.O(fileL.getAbsolutePath(), bitmapCreateBitmap, vl.o.a().b);
                bitmapCreateBitmap.recycle();
            }
        }
    }

    public static d10 g(RectF rectF) {
        if (rectF == null) {
            return null;
        }
        return new d10(rectF.left, rectF.top, rectF.right, rectF.bottom, 2);
    }

    public static tt5 h(Context context) {
        ProviderInfo providerInfo;
        bd4 bd4Var;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        e07.o(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            bd4Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                bd4Var = new bd4(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
            }
        }
        if (bd4Var == null) {
            return null;
        }
        return new tt5(new st5(context, bd4Var));
    }

    public static String i(String str, Rect rect, xzc xzcVar) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, null);
        if (bitmapDecodeFile == null) {
            udd.s("xs7", "cropImage: failed, no file at path " + str, null);
            return null;
        }
        int i2 = rect.left;
        int i3 = rect.top;
        int iWidth = rect.width();
        int iHeight = rect.height();
        udd.p("xs7", "cropImage: sourceWidth=%d, sourceHeight=%d, x=%d, y=%d, width=%d, height=%d", Integer.valueOf(bitmapDecodeFile.getWidth()), Integer.valueOf(bitmapDecodeFile.getHeight()), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(iWidth), Integer.valueOf(iHeight));
        if (i2 + iWidth > bitmapDecodeFile.getWidth() || i3 + iHeight > bitmapDecodeFile.getHeight()) {
            ((r4a) ((o2a) vl.b()).g()).c(new HandledException("wrong image crop params"), true);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFile, i2, i3, iWidth, iHeight);
        if (bitmapCreateBitmap != bitmapDecodeFile) {
            bitmapDecodeFile.recycle();
        }
        vqc vqcVar = (vqc) xzcVar;
        vqcVar.getClass();
        int iO = (int) vqcVar.o(PmsKey.f77minimagesidesize, 64);
        if (bitmapCreateBitmap.getWidth() < iO || bitmapCreateBitmap.getHeight() < iO) {
            udd.s("xs7", "Crop width and height must be >= 64", null);
            Locale locale = Locale.ENGLISH;
            ((r4a) ((o2a) vl.b()).g()).c(new HandledException("Crop rect = " + rect + " doesn't fit. Crop width and height must be >= 64"), true);
            double d2 = iO;
            int iMax = Math.max((int) Math.ceil(d2 / bitmapCreateBitmap.getWidth()), (int) Math.ceil(d2 / bitmapCreateBitmap.getHeight()));
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, bitmapCreateBitmap.getWidth() * iMax, bitmapCreateBitmap.getHeight() * iMax, false);
            if (bitmapCreateScaledBitmap != bitmapCreateBitmap) {
                bitmapCreateBitmap.recycle();
            }
            bitmapCreateBitmap = bitmapCreateScaledBitmap;
        }
        mg5 mg5VarH = ((o2a) vl.b()).h();
        mg5VarH.getClass();
        File fileO = mg5VarH.o(null, "jpg");
        at7.O(fileO.getAbsolutePath(), bitmapCreateBitmap, vl.o.a().b);
        return fileO.getAbsolutePath();
    }

    public static void l() {
        if (mze.a >= 18) {
            Trace.endSection();
        }
    }

    public static boolean m(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static duf n(o10 o10Var) {
        n10 n10Var = o10Var.d;
        String str = o10Var.r;
        if (n10Var != null && n10Var.a > 0) {
            String str2 = n10Var.h;
            if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                return new duf(str2);
            }
        }
        File file = !TextUtils.isEmpty(str) ? new File(str) : null;
        if (file != null) {
            boolean zExists = file.exists();
            if (!zExists && (n10Var == null || n10Var.a == 0)) {
                return new duf(Boolean.TRUE);
            }
            if (zExists) {
                return new duf(file);
            }
        }
        if (n10Var != null) {
            File fileS = ((o2a) vl.b()).h().s(n10Var.a);
            if (fileS.exists()) {
                return new duf(fileS);
            }
        }
        return new duf(Boolean.FALSE);
    }

    public static String o(Context context, Locale locale, long j2, long j3, boolean z2) {
        long j4 = j3 - j2;
        l04 l04VarG = l04.g(j2, TimeZone.getDefault());
        if (j4 < 86400000) {
            return C(l04.g(j3, TimeZone.getDefault()), l04.g(j2, TimeZone.getDefault())) ? p(context, j2, locale) : z2 ? j4 < 14400000 ? p(context, j2, locale) : context.getString(avb.tt_dates_yesterday) : String.format(context.getString(avb.tt_dates_yesterday_at), p(context, j2, locale));
        }
        l04 l04VarG2 = l04.g(j3, TimeZone.getDefault());
        l04VarG.f();
        Integer num = l04VarG.c;
        l04VarG.f();
        l04 l04VarL = new l04(l04VarG.a, l04VarG.b, num, 0, 0, 0, 0).l(1);
        l04VarG2.f();
        Integer num2 = l04VarG2.c;
        l04VarG2.f();
        return l04VarL.equals(new l04(l04VarG2.a, l04VarG2.b, num2, 0, 0, 0, 0)) ? z2 ? context.getString(avb.tt_dates_yesterday) : String.format(context.getString(avb.tt_dates_yesterday_at), p(context, j2, locale)) : l04VarG.a.equals(l04VarG2.a) ? x(locale, j2, false) : x(locale, j2, true);
    }

    public static String p(Context context, long j2, Locale locale) {
        String str;
        synchronized (c) {
            str = u(context, locale).format(Long.valueOf(j2));
        }
        return str;
    }

    public static String q(long j2) {
        int i2 = ((int) j2) / 60;
        long j3 = j2 - (i2 * 60);
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(":");
        sb.append(j3 < 10 ? "0" : "");
        sb.append(j3);
        return sb.toString();
    }

    public static String r(int i2, int i3, Context context) {
        String[] strArr = dhe.b;
        return String.format(context.getResources().getQuantityString(i2, i3), Integer.valueOf(i3));
    }

    public static c9e s(String str) throws JSONException {
        Object kccVar;
        LinkedHashMap linkedHashMap;
        Set setH;
        String str2;
        String str3;
        String str4;
        String string;
        JSONObject jSONObject = new JSONObject(str);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JSONObject jSONObject2 = jSONObject.getJSONObject("properties");
        JSONArray jSONArrayNames = jSONObject2.names();
        int length = jSONArrayNames != null ? jSONArrayNames.length() : 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (jSONArrayNames != null && (string = jSONArrayNames.getString(i2)) != null) {
                linkedHashMap2.put(string, jSONObject2.getString(string));
            }
        }
        String str5 = "versionName";
        String string2 = jSONObject.getString("versionName");
        long j2 = jSONObject.getLong("versionCode");
        String str6 = "packageName";
        String strOptString = jSONObject.optString("packageName");
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        if (strOptString == null) {
            try {
                Context context = nne.d;
                if (context == null) {
                    context = null;
                }
                kccVar = context.getPackageName();
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            if (mcc.a(kccVar) != null) {
                kccVar = "NA";
            }
            strOptString = (String) kccVar;
        }
        String str7 = "environment";
        String strOptString2 = jSONObject.optString("environment");
        if (strOptString2.length() <= 0) {
            strOptString2 = null;
        }
        String strOptString3 = jSONObject.optString("buildUuid");
        if (strOptString3.length() <= 0) {
            strOptString3 = null;
        }
        String strOptString4 = jSONObject.optString("sessionUuid");
        if (strOptString4.length() <= 0) {
            strOptString4 = null;
        }
        if (strOptString4 == null) {
            strOptString4 = UUID.randomUUID().toString();
        }
        String string3 = jSONObject.getString("device");
        String string4 = jSONObject.getString("deviceId");
        String string5 = jSONObject.getString("vendor");
        String string6 = jSONObject.getString("osVersion");
        boolean z2 = jSONObject.getBoolean("inBackground");
        boolean z3 = jSONObject.getBoolean("isRooted");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hostedLibrariesInfo");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            linkedHashMap = linkedHashMap2;
            setH = qw4.a;
        } else {
            u3d u3dVar = new u3d();
            int length2 = jSONArrayOptJSONArray.length();
            linkedHashMap = linkedHashMap2;
            int i3 = 0;
            while (i3 < length2) {
                int i4 = length2;
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i3);
                JSONArray jSONArray = jSONArrayOptJSONArray;
                String string7 = jSONObject3.getString(str6);
                String str8 = str6;
                String string8 = jSONObject3.getString(str5);
                String strOptString5 = jSONObject3.optString("buildUuid");
                if (strOptString5.length() > 0) {
                    str2 = str5;
                    str3 = strOptString5;
                } else {
                    str2 = str5;
                    str3 = null;
                }
                String strOptString6 = jSONObject3.optString(str7);
                if (strOptString6.length() > 0) {
                    str4 = str7;
                } else {
                    str4 = str7;
                    strOptString6 = null;
                }
                u3dVar.add(new lk6(string7, string8, str3, strOptString6));
                i3++;
                length2 = i4;
                jSONArrayOptJSONArray = jSONArray;
                str6 = str8;
                str5 = str2;
                str7 = str4;
            }
            setH = z3d.h(u3dVar);
        }
        return new c9e(string2, j2, strOptString, strOptString2, strOptString3, strOptString4, string3, string4, string5, string6, z2, z3, linkedHashMap, setH);
    }

    public static Bitmap t(Uri uri) throws Throwable {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = vl.o.getContentResolver();
        ParcelFileDescriptor parcelFileDescriptor = null;
        bitmapDecodeFile = null;
        bitmapDecodeFile = null;
        Bitmap bitmapDecodeFile = null;
        try {
            try {
                parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
            } catch (IOException e2) {
                e = e2;
                parcelFileDescriptorOpenFileDescriptor = null;
            } catch (Throwable th) {
                th = th;
                ete.n(parcelFileDescriptor);
                throw th;
            }
            try {
                FileDescriptor fileDescriptor = parcelFileDescriptorOpenFileDescriptor.getFileDescriptor();
                int i2 = at7.z0;
                int iE = new v25(fileDescriptor).e(1, "Orientation");
                parcelFileDescriptorOpenFileDescriptor.close();
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor2 = contentResolver.openFileDescriptor(uri, "r");
                Point pointQ = at7.q(parcelFileDescriptorOpenFileDescriptor2.getFileDescriptor(), iE);
                parcelFileDescriptorOpenFileDescriptor2.close();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = at7.v(pointQ, 2048, 2048);
                parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, "r");
                Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                parcelFileDescriptorOpenFileDescriptor.close();
                int iW = at7.w(iE);
                if (iW == 0) {
                    ete.n(parcelFileDescriptorOpenFileDescriptor);
                    return bitmapDecodeFileDescriptor;
                }
                Matrix matrix = new Matrix();
                matrix.setRotate(iW);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeFileDescriptor, 0, 0, bitmapDecodeFileDescriptor.getWidth(), bitmapDecodeFileDescriptor.getHeight(), matrix, true);
                bitmapDecodeFileDescriptor.recycle();
                ete.n(parcelFileDescriptorOpenFileDescriptor);
                return bitmapCreateBitmap;
            } catch (IOException e3) {
                e = e3;
                if (e instanceof FileNotFoundException) {
                    String string = uri.toString();
                    try {
                        if (new File(string).exists()) {
                            bitmapDecodeFile = BitmapFactory.decodeFile(string, new BitmapFactory.Options());
                        } else {
                            udd.R("xs7", null, "file by path %s not exists", Arrays.copyOf(new Object[]{string}, 1));
                        }
                    } catch (Throwable th2) {
                        udd.S("xs7", "getBitmapFromExternalStorage fail", th2);
                    }
                } else {
                    udd.s("xs7", "getBitmapFromPath: failed to get bitmap", e);
                }
                ete.n(parcelFileDescriptorOpenFileDescriptor);
                return bitmapDecodeFile;
            }
        } catch (Throwable th3) {
            th = th3;
            parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
            ete.n(parcelFileDescriptor);
            throw th;
        }
    }

    public static DateFormat u(Context context, Locale locale) {
        boolean zBooleanValue;
        if (b == null) {
            synchronized (t) {
                try {
                    if (s == null) {
                        s = Boolean.valueOf(android.text.format.DateFormat.is24HourFormat(context));
                    }
                    zBooleanValue = s.booleanValue();
                } catch (Throwable th) {
                    throw th;
                }
            }
            b = new SimpleDateFormat(zBooleanValue ? "HH:mm" : "h:mm a", locale);
        }
        return b;
    }

    public static sz0 v(long j2, long j3) {
        long j4 = 0;
        int i2 = 10;
        if (j2 <= 0) {
            return new sz0(j4, i2, 1, false);
        }
        long j5 = j3 - j2;
        if (j5 < 0) {
            return new sz0(j4, i2, 1, false);
        }
        int i3 = 2;
        if (C(l04.g(j3, TimeZone.getDefault()), l04.g(j2, TimeZone.getDefault()))) {
            if (j5 < 60000) {
                return new sz0(j4, 1, 1, false);
            }
            if (j5 < 3600000) {
                return new sz0((int) (j5 / 60000), i3, 1, false);
            }
            if (j5 < 86400000) {
                return new sz0((int) (j5 / 3600000), 3, 1, false);
            }
        }
        if (j5 < 3600000) {
            return new sz0((int) (j5 / 60000), i3, 1, false);
        }
        int i4 = 4;
        if (j5 < 86400000) {
            return new sz0(j2, i4, 1, false);
        }
        if (j5 < 129600000) {
            return new sz0(j4, i4, 1, false);
        }
        return l04.g(j2, TimeZone.getDefault()).a.equals(l04.g(j3, TimeZone.getDefault()).a) ? new sz0(j2, 9, 1, false) : new sz0(j2, 8, 1, false);
    }

    public static String w(Locale locale, long j2, boolean z2) {
        String str;
        if (z2) {
            synchronized (k) {
                if (j == null) {
                    j = new SimpleDateFormat("d MMM yyyy", locale);
                }
                str = j.format(Long.valueOf(j2));
            }
        } else {
            synchronized (i) {
                if (h == null) {
                    h = new SimpleDateFormat("d MMM", locale);
                }
                str = h.format(Long.valueOf(j2));
            }
        }
        return str;
    }

    public static String x(Locale locale, long j2, boolean z2) {
        String str;
        String str2;
        if (z2) {
            synchronized (g) {
                if (f == null) {
                    f = new SimpleDateFormat("d MMM yyyy", locale);
                }
                str2 = f.format(Long.valueOf(j2));
            }
            return str2;
        }
        synchronized (e) {
            if (d == null) {
                d = new SimpleDateFormat("d MMM", locale);
            }
            str = d.format(Long.valueOf(j2));
        }
        return str;
    }

    public static String y(Context context, Locale locale, long j2, boolean z2) {
        String strW;
        String string = context.getString(avb.tt_at);
        if (z2) {
            synchronized (m) {
                if (l == null) {
                    l = new SimpleDateFormat("dd.MM.yy", locale);
                }
                strW = l.format(Long.valueOf(j2));
            }
        } else {
            strW = w(locale, j2, false);
        }
        return String.format(string, strW, p(context, j2, locale));
    }

    public static Handler z() {
        if (a != null) {
            return a;
        }
        synchronized (xs7.class) {
            try {
                if (a == null) {
                    a = Handler.createAsync(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    public y29 j(e39 e39Var) {
        ByteBuffer byteBuffer = e39Var.o;
        byteBuffer.getClass();
        swb.e(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (e39Var.f(Integer.MIN_VALUE)) {
            return null;
        }
        return k(e39Var, byteBuffer);
    }

    public abstract y29 k(e39 e39Var, ByteBuffer byteBuffer);
}
