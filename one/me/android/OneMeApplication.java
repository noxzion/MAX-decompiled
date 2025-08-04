package one.me.android;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Looper;
import android.os.SystemClock;
import android.util.LruCache;
import com.jakewharton.processphoenix.ProcessPhoenix;
import defpackage.di;
import defpackage.di3;
import defpackage.eg4;
import defpackage.eq6;
import defpackage.es7;
import defpackage.ez3;
import defpackage.fja;
import defpackage.fn6;
import defpackage.fq6;
import defpackage.ft3;
import defpackage.hhd;
import defpackage.hw4;
import defpackage.j54;
import defpackage.jae;
import defpackage.k61;
import defpackage.ka3;
import defpackage.lxc;
import defpackage.ly9;
import defpackage.m29;
import defpackage.my9;
import defpackage.n1b;
import defpackage.n5a;
import defpackage.ne6;
import defpackage.nhe;
import defpackage.nma;
import defpackage.o23;
import defpackage.o2a;
import defpackage.oe6;
import defpackage.oma;
import defpackage.p23;
import defpackage.pu5;
import defpackage.qa3;
import defpackage.qcd;
import defpackage.qk8;
import defpackage.r1g;
import defpackage.r7e;
import defpackage.s16;
import defpackage.sa3;
import defpackage.su5;
import defpackage.t52;
import defpackage.t97;
import defpackage.tn7;
import defpackage.tzd;
import defpackage.udd;
import defpackage.wy9;
import defpackage.x4a;
import defpackage.xce;
import defpackage.zg4;
import defpackage.zo;
import defpackage.zu4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006B\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\r²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002"}, d2 = {"Lone/me/android/OneMeApplication;", "Landroid/app/Application;", "Lqa3;", "Ljae;", "", "Lne6;", "Loe6;", "<init>", "()V", "Lnne;", "tracer", "Lsne;", "report", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class OneMeApplication extends Application implements qa3, jae, ne6, oe6 {
    public static final /* synthetic */ int w0 = 0;
    public final String Y;
    public final r7e Z;
    public final t97 a = ez3.O(3, new m29(16));
    public final zo b = zo.a;
    public final ArrayList c = new ArrayList();
    public final r7e o = new r7e(new m29(17));
    public final long X = SystemClock.elapsedRealtime();

    public OneMeApplication() {
        String name = OneMeApplication.class.getName();
        this.Y = name;
        Looper.getMainLooper();
        new es7();
        oma omaVar = oma.APP_INIT;
        zo.b.k(omaVar, new nma(omaVar, SystemClock.elapsedRealtime()));
        udd.e = new n5a();
        int i = tzd.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "AppVersion 25.7.2(6386)--1", null);
        }
        this.Z = new r7e(new ly9(this, 4));
    }

    @Override // defpackage.qa3
    public final sa3 a() {
        return (sa3) o2a.a.getAccessor().c(sa3.class);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        int i = 10;
        int i2 = 15;
        int i3 = 14;
        int i4 = 3;
        int i5 = 1;
        int i6 = 0;
        int i7 = 18;
        int i8 = fja.d;
        if (!r1g.p("ru")) {
            Locale locale = new Locale("ru");
            Locale.setDefault(locale);
            Configuration configuration = new Configuration();
            configuration.fontScale = 0.0f;
            configuration.setLocale(locale);
            configuration.setLayoutDirection(locale);
            context = context.createConfigurationContext(configuration);
        }
        super.attachBaseContext(context);
        if (ProcessPhoenix.a(this)) {
            return;
        }
        wy9 wy9Var = new wy9(context, this);
        hhd.a = hhd.G(wy9Var);
        su5 su5VarC = c();
        zu4 zu4Var = new zu4(wy9Var, 20, this);
        hw4 hw4Var = hw4.a;
        pu5 pu5VarA = su5VarC.a("Tracer", hw4Var, zu4Var);
        ArrayList arrayList = this.c;
        arrayList.add(pu5VarA);
        pu5 pu5VarA2 = c().a("Scout", Collections.singletonList(pu5VarA), new eg4(this, wy9Var));
        arrayList.add(pu5VarA2);
        arrayList.add(c().a("Protobuf", Collections.singletonList(pu5VarA), new m29(9)));
        b(c(), "LibraryUpgrade", hw4Var, new ly9(this, i6));
        c().a("Account", Collections.singletonList(pu5VarA2), new m29(12));
        b(c(), "AnrWatcher", hw4Var, new ly9(this, i5));
        c().a("SetupRx", hw4.a, new m29(13));
        c().a("RxJavaPlugins.setErrorHandler", hw4.a, new ly9(this, 2));
        pu5 pu5VarA3 = c().a("Chroma.init", hw4Var, new ly9(this, i4));
        b(c(), "AppTracerCrashService", hw4Var, new m29(i3));
        b(c(), "IoPoolSize", Collections.singletonList(b(c(), "Logger", hw4Var, new m29(i2))), new m29(i7));
        b(c(), "Fresco", hw4Var, new m29(26));
        b(c(), "Theme background warmup", hw4Var, new ly9(this, i3));
        b(c(), "Chroma.dynamicChange", Collections.singletonList(pu5VarA3), new ly9(this, i2));
        b(c(), "DynamicFont", hw4Var, new ly9(this, i7));
        b(c(), "NativeMedia", hw4Var, new my9(16));
        b(c(), "EmojiProvider", hw4Var, new my9(17));
        b(c(), "Animoji warmup", hw4Var, new my9(i7));
        b(c(), "VisibilityController", hw4Var, new m29(7));
        b(c(), "ProxyChangeListener", hw4Var, new m29(8));
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        pu5 pu5VarB = b(c(), "InitialDataStorage.Banners", hw4Var, new qk8(i, atomicBoolean));
        AtomicReference atomicReference = new AtomicReference(Boolean.FALSE);
        b(c(), "LegacyChats", p23.B(b(c(), "InitialDataStorage.Chats&Folders", Collections.singletonList(pu5VarB), new ft3(atomicReference, i5)), pu5VarB), new k61(this, atomicBoolean, atomicReference, i4));
        b(c(), "RemoveAccountIfNeed", hw4Var, new m29(i));
        b(c(), "Folders Warmup", hw4Var, new m29(11));
    }

    public final pu5 b(su5 su5Var, String str, Iterable iterable, s16 s16Var) {
        ArrayList arrayList = this.c;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (hhd.f(((pu5) it.next()).a, str)) {
                    throw new IllegalStateException(("Task " + str + " is root").toString());
                }
            }
        }
        return su5Var.a(str, o23.i0(arrayList, iterable), s16Var);
    }

    public final su5 c() {
        return (su5) this.a.getValue();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        Context applicationContext = super.getApplicationContext();
        return applicationContext == null ? this : applicationContext;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SharedPreferences getSharedPreferences(String str, int i) {
        qcd qcdVar = (qcd) this.Z.getValue();
        return (SharedPreferences) ((ConcurrentHashMap) qcdVar.b.getValue()).computeIfAbsent(str, new di(17, new lxc(qcdVar, str, 2)));
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ka3 ka3Var = (ka3) this.o.getValue();
        ka3Var.getClass();
        boolean z = (configuration.uiMode & 48) == 32;
        Boolean bool = ka3Var.b;
        j54 j54Var = ka3Var.a;
        if (bool == null) {
            ka3Var.b = Boolean.valueOf(z);
            ka3Var.c = Float.valueOf(configuration.fontScale);
            ((xce) ((t97) j54Var.X).getValue()).b(true);
            return;
        }
        if (bool.booleanValue() != z) {
            udd.q("ka3", "onConfigurationChanged: system night mode changed to " + z);
            ka3Var.b = Boolean.valueOf(z);
            ((xce) ((t97) j54Var.X).getValue()).b(true);
        }
        if (ka3Var.c.floatValue() != configuration.fontScale) {
            udd.q("ka3", "onConfigurationChanged: fontScale changed from " + ka3Var.c + " to " + configuration.fontScale);
            ka3Var.c = Float.valueOf(configuration.fontScale);
            zg4.b().c();
            ((n1b) ((t97) j54Var.b).getValue()).a();
            ((di3) ((t97) j54Var.c).getValue()).e();
            ((t52) ((t97) j54Var.o).getValue()).s();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01f3  */
    @Override // android.app.Application
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: one.me.android.OneMeApplication.onCreate():void");
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i < 40 || ProcessPhoenix.a(this)) {
            return;
        }
        udd.q(this.Y, "onTrimMemory: TRIM_MEMORY_BACKGROUND");
        fq6 fq6Var = (fq6) o2a.a.getAccessor().c(fq6.class);
        ((x4a) fq6Var.d.getValue()).a().execute(new eq6(0, fq6Var));
        LruCache lruCache = nhe.a;
        udd.q("ThemeBackgroundCache", "clear cache of themes.");
        nhe.a.evictAll();
    }
}
