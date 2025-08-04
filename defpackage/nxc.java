package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.database.DatabaseIOException;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class nxc implements fw0, bf8, go4, u1e, uvc, ot4, Provider {
    public static final String[] X = {"id", "key", "metadata"};
    public Object a;
    public Object b;
    public Object c;
    public Object o;

    public /* synthetic */ nxc(Object obj) {
        this.b = obj;
    }

    public static void p(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        StringBuilder sbN = me4.n(str, ": EGL error: 0x");
        sbN.append(Integer.toHexString(iEglGetError));
        throw new RuntimeException(sbN.toString());
    }

    public static void y(String str) throws NoSuchAlgorithmException, IOException {
        try {
            File file = new File(str);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        String.format("%32x", new BigInteger(1, messageDigest.digest()));
                        fileInputStream.close();
                        return;
                    }
                    messageDigest.update(bArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | SecurityException | NoSuchAlgorithmException e) {
            e.toString();
        }
    }

    @Override // defpackage.go4
    public void A(int i, re8 re8Var) {
        if (T(i, re8Var)) {
            ((eo4) this.c).f();
        }
    }

    public k96 B(ic8 ic8Var) {
        yc3 yc3Var;
        synchronized (this.a) {
            yc3Var = (yc3) ((yr) this.c).get(ic8Var);
        }
        if (yc3Var != null) {
            return yc3Var.b;
        }
        return null;
    }

    @Override // defpackage.bf8
    public void D(int i, re8 re8Var, i78 i78Var) {
        if (T(i, re8Var)) {
            ((af8) this.b).c(i78Var);
        }
    }

    @Override // defpackage.bf8
    public void E(int i, re8 re8Var, i78 i78Var) {
        if (T(i, re8Var)) {
            ((af8) this.b).m(i78Var);
        }
    }

    @Override // defpackage.go4
    public void F(int i, re8 re8Var) {
        if (T(i, re8Var)) {
            ((eo4) this.c).c();
        }
    }

    public void G(SQLiteDatabase sQLiteDatabase) throws SQLException {
        String str = (String) this.a;
        str.getClass();
        e1f.b(sQLiteDatabase, 1, str, 1);
        String str2 = (String) this.o;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + ((String) this.o) + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }

    @Override // defpackage.go4
    public void H(int i, re8 re8Var) {
        if (T(i, re8Var)) {
            ((eo4) this.c).b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object I(long r27, java.lang.String r29, defpackage.eu0 r30, defpackage.yt0 r31, kotlin.coroutines.Continuation r32) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxc.I(long, java.lang.String, eu0, yt0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean J(ic8 ic8Var) {
        boolean z;
        synchronized (this.a) {
            z = ((yr) this.c).get(ic8Var) != null;
        }
        return z;
    }

    @Override // defpackage.bf8
    public void K(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        if (T(i, re8Var)) {
            ((af8) this.b).g(xi7Var, i78Var);
        }
    }

    @Override // defpackage.bf8
    public void L(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        if (T(i, re8Var)) {
            ((af8) this.b).l(xi7Var, i78Var);
        }
    }

    public boolean M(String str) {
        String str2 = (String) this.a;
        if (str2 == null) {
            this.a = str;
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String str3 = (String) this.c;
        if (str3 == null) {
            this.c = str;
            return false;
        }
        if (str.equals(str3)) {
            return true;
        }
        if (((HashSet) this.o) == null) {
            HashSet hashSet = new HashSet(16);
            this.o = hashSet;
            hashSet.add((String) this.a);
            ((HashSet) this.o).add((String) this.c);
        }
        return !((HashSet) this.o).add(str);
    }

    public boolean N(ic8 ic8Var, int i) {
        yc3 yc3Var;
        synchronized (this.a) {
            yc3Var = (yc3) ((yr) this.c).get(ic8Var);
        }
        cd8 cd8Var = (cd8) ((WeakReference) this.o).get();
        return yc3Var != null && yc3Var.e.a(i) && cd8Var != null && cd8Var.s.s().a(i);
    }

    public boolean O(ic8 ic8Var, int i) {
        yc3 yc3Var;
        synchronized (this.a) {
            yc3Var = (yc3) ((yr) this.c).get(ic8Var);
        }
        return yc3Var != null && yc3Var.d.a(i);
    }

    public boolean P(ic8 ic8Var, v1d v1dVar) {
        yc3 yc3Var;
        synchronized (this.a) {
            yc3Var = (yc3) ((yr) this.c).get(ic8Var);
        }
        if (yc3Var != null) {
            w1d w1dVar = yc3Var.d;
            w1dVar.getClass();
            v1dVar.getClass();
            if (w1dVar.a.contains(v1dVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007b, code lost:
    
        r9.F(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r1.reset();
        r6.E(r9.c, r9.a);
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f2  */
    @Override // defpackage.u1e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Q(byte[] r33, int r34, int r35, defpackage.t1e r36, defpackage.nf3 r37) {
        /*
            Method dump skipped, instructions count: 736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxc.Q(byte[], int, int, t1e, nf3):void");
    }

    @Override // defpackage.u1e
    public int R() {
        return 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if (r5 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        y(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void S(int r6, java.lang.String r7) throws java.security.NoSuchAlgorithmException, java.io.IOException {
        /*
            r5 = this;
            java.lang.String r0 = "nativeLoad() returned error for "
            java.lang.Object r1 = r5.c
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            if (r1 != 0) goto Lc
            java.lang.System.load(r7)
            return
        Lc:
            r1 = 4
            r6 = r6 & r1
            if (r6 != r1) goto L15
            java.lang.Object r6 = r5.a
        L12:
            java.lang.String r6 = (java.lang.String) r6
            goto L18
        L15:
            java.lang.Object r6 = r5.o
            goto L12
        L18:
            r1 = 0
            java.lang.Object r2 = r5.b     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L64
            java.lang.Runtime r2 = (java.lang.Runtime) r2     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L64
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L64
            java.lang.Object r3 = r5.c     // Catch: java.lang.Throwable -> L5e
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r5 = r5.b     // Catch: java.lang.Throwable -> L5e
            java.lang.Runtime r5 = (java.lang.Runtime) r5     // Catch: java.lang.Throwable -> L5e
            java.lang.Class<com.facebook.soloader.SoLoader> r4 = com.facebook.soloader.SoLoader.class
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.Throwable -> L5c
            java.lang.Object[] r6 = new java.lang.Object[]{r7, r4, r6}     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r5 = r3.invoke(r5, r6)     // Catch: java.lang.Throwable -> L5c
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L5c
            if (r5 != 0) goto L42
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3f
            if (r5 == 0) goto L3e
            y(r7)
        L3e:
            return
        L3f:
            r6 = move-exception
            r1 = r5
            goto L60
        L42:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            r6.append(r7)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = ": "
            r6.append(r0)     // Catch: java.lang.Throwable -> L3f
            r6.append(r5)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L3f
            hld r5 = new hld     // Catch: java.lang.Throwable -> L5c
            r5.<init>(r7, r1)     // Catch: java.lang.Throwable -> L5c
            throw r5     // Catch: java.lang.Throwable -> L5c
        L5c:
            r6 = move-exception
            goto L60
        L5e:
            r5 = move-exception
            r6 = r5
        L60:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5c
            throw r6     // Catch: java.lang.Throwable -> L62 java.lang.Throwable -> L64 java.lang.Throwable -> L64 java.lang.Throwable -> L64
        L62:
            r5 = move-exception
            goto L83
        L64:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L62
            r5.<init>()     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = "nativeLoad() error during invocation for "
            r5.append(r6)     // Catch: java.lang.Throwable -> L62
            r5.append(r7)     // Catch: java.lang.Throwable -> L62
            java.lang.String r6 = ": "
            r5.append(r6)     // Catch: java.lang.Throwable -> L62
            r5.append(r1)     // Catch: java.lang.Throwable -> L62
            java.lang.String r1 = r5.toString()     // Catch: java.lang.Throwable -> L62
            java.lang.RuntimeException r5 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L62
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L62
            throw r5     // Catch: java.lang.Throwable -> L62
        L83:
            if (r1 == 0) goto L88
            y(r7)
        L88:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxc.S(int, java.lang.String):void");
    }

    public boolean T(int i, re8 re8Var) {
        mf8 mf8Var = (mf8) this.a;
        re8 re8VarB = null;
        if (re8Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= mf8Var.c.size()) {
                    break;
                }
                if (((re8) mf8Var.c.get(i2)).d == re8Var.d) {
                    re8VarB = re8Var.b(Pair.create(mf8Var.b, re8Var.a));
                    break;
                }
                i2++;
            }
            if (re8VarB == null) {
                return false;
            }
        }
        int i3 = i + mf8Var.d;
        af8 af8Var = (af8) this.b;
        int i4 = af8Var.b;
        pf8 pf8Var = (pf8) this.o;
        if (i4 != i3 || !mze.a((re8) af8Var.c, re8VarB)) {
            this.b = new af8((CopyOnWriteArrayList) ((af8) pf8Var.j).d, i3, re8VarB, 0L);
        }
        eo4 eo4Var = (eo4) this.c;
        if (eo4Var.a == i3 && mze.a(eo4Var.b, re8VarB)) {
            return true;
        }
        this.c = new eo4(((eo4) pf8Var.k).c, i3, re8VarB);
        return true;
    }

    public void U() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.a;
        if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglDestroySurface(eGLDisplay, (EGLSurface) this.c);
            EGL14.eglDestroyContext((EGLDisplay) this.a, (EGLContext) this.b);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.a);
        }
        ((Surface) this.o).release();
        this.a = EGL14.EGL_NO_DISPLAY;
        this.b = EGL14.EGL_NO_CONTEXT;
        this.c = EGL14.EGL_NO_SURFACE;
        this.o = null;
    }

    public void V(ic8 ic8Var) {
        synchronized (this.a) {
            try {
                yc3 yc3Var = (yc3) ((yr) this.c).remove(ic8Var);
                if (yc3Var == null) {
                    return;
                }
                ((yr) this.b).remove(yc3Var.a);
                yc3Var.b.j();
                cd8 cd8Var = (cd8) ((WeakReference) this.o).get();
                if (cd8Var == null || cd8Var.i()) {
                    return;
                }
                oze.W(cd8Var.l, new uc3(cd8Var, ic8Var, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fw0
    public void a(HashMap map) throws DatabaseIOException {
        try {
            SQLiteDatabase writableDatabase = ((c04) this.b).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                G(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    m(writableDatabase, (dw0) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                ((SparseArray) this.c).clear();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.fw0
    public void b(dw0 dw0Var, boolean z) {
        SparseArray sparseArray = (SparseArray) this.c;
        int i = dw0Var.a;
        if (z) {
            sparseArray.delete(i);
        } else {
            sparseArray.put(i, null);
        }
    }

    @Override // defpackage.ot4
    public void c(final a06 a06Var) {
        if (!tic.c((c97) this.o)) {
            udd.q("tt5", "Font already loading");
            return;
        }
        du9 du9Var = new du9(new m5(14, this));
        t97 t97Var = (t97) this.b;
        mbe mbeVar = (mbe) t97Var.getValue();
        mbeVar.getClass();
        nu9 nu9VarN = du9Var.r(((nbe) mbeVar).a()).n(((nbe) ((mbe) t97Var.getValue())).b());
        final int i = 0;
        final int i2 = 1;
        c97 c97Var = new c97(new of3(this) { // from class: qae
            public final /* synthetic */ nxc b;

            {
                this.b = this;
            }

            @Override // defpackage.of3
            public final void accept(Object obj) {
                a06 a06Var2 = a06Var;
                nxc nxcVar = this.b;
                switch (i) {
                    case 0:
                        nxcVar.getClass();
                        udd.n("tt5", "Tam emoji font loaded");
                        a06Var2.B((o39) obj);
                        break;
                    default:
                        Throwable th = (Throwable) obj;
                        ((r4a) ((g15) ((t97) nxcVar.c).getValue())).c(new HandledException("Can't load emoji font", th), true);
                        a06Var2.A(th);
                        break;
                }
            }
        }, new of3(this) { // from class: qae
            public final /* synthetic */ nxc b;

            {
                this.b = this;
            }

            @Override // defpackage.of3
            public final void accept(Object obj) {
                a06 a06Var2 = a06Var;
                nxc nxcVar = this.b;
                switch (i2) {
                    case 0:
                        nxcVar.getClass();
                        udd.n("tt5", "Tam emoji font loaded");
                        a06Var2.B((o39) obj);
                        break;
                    default:
                        Throwable th = (Throwable) obj;
                        ((r4a) ((g15) ((t97) nxcVar.c).getValue())).c(new HandledException("Can't load emoji font", th), true);
                        a06Var2.A(th);
                        break;
                }
            }
        }, z3d.i);
        nu9VarN.a(c97Var);
        this.o = c97Var;
    }

    @Override // defpackage.fw0
    public void d(dw0 dw0Var) {
        ((SparseArray) this.c).put(dw0Var.a, dw0Var);
    }

    @Override // defpackage.bf8
    public void e(int i, re8 re8Var, xi7 xi7Var, i78 i78Var) {
        if (T(i, re8Var)) {
            ((af8) this.b).e(xi7Var, i78Var);
        }
    }

    @Override // defpackage.fw0
    public boolean f() throws DatabaseIOException {
        try {
            SQLiteDatabase readableDatabase = ((c04) this.b).getReadableDatabase();
            String str = (String) this.a;
            str.getClass();
            return e1f.a(readableDatabase, 1, str) != -1;
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.go4
    public void g(int i, re8 re8Var, Exception exc) {
        if (T(i, re8Var)) {
            ((eo4) this.c).e(exc);
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new etf((Executor) ((Provider) this.a).get(), (a15) ((Provider) this.b).get(), (i37) ((Provider) this.c).get(), (m7e) ((Provider) this.o).get());
    }

    @Override // defpackage.fw0
    public void h(HashMap map) throws DatabaseIOException {
        SparseArray sparseArray = (SparseArray) this.c;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = ((c04) this.b).getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i = 0; i < sparseArray.size(); i++) {
                try {
                    dw0 dw0Var = (dw0) sparseArray.valueAt(i);
                    if (dw0Var == null) {
                        int iKeyAt = sparseArray.keyAt(i);
                        String str = (String) this.o;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(iKeyAt)});
                    } else {
                        m(writableDatabase, dw0Var);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.fw0
    public void i(long j) {
        String hexString = Long.toHexString(j);
        this.a = hexString;
        this.o = rf0.h("ExoPlayerCacheIndex", hexString);
    }

    @Override // defpackage.fw0
    public void j(HashMap map, SparseArray sparseArray) throws DatabaseIOException {
        c04 c04Var = (c04) this.b;
        oyb.k(((SparseArray) this.c).size() == 0);
        try {
            SQLiteDatabase readableDatabase = c04Var.getReadableDatabase();
            String str = (String) this.a;
            str.getClass();
            if (e1f.a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = c04Var.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    G(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = c04Var.getReadableDatabase();
            String str2 = (String) this.o;
            str2.getClass();
            Cursor cursorQuery = readableDatabase2.query(str2, X, null, null, null, null, null);
            while (cursorQuery.moveToNext()) {
                try {
                    int i = cursorQuery.getInt(0);
                    String string = cursorQuery.getString(1);
                    string.getClass();
                    map.put(string, new dw0(i, string, mif.a(new DataInputStream(new ByteArrayInputStream(cursorQuery.getBlob(2))))));
                    sparseArray.put(i, string);
                } finally {
                }
            }
            cursorQuery.close();
        } catch (SQLiteException e) {
            map.clear();
            sparseArray.clear();
            throw new DatabaseIOException(e);
        }
    }

    @Override // defpackage.fw0
    public void k() throws DatabaseIOException {
        c04 c04Var = (c04) this.b;
        String str = (String) this.a;
        str.getClass();
        try {
            String strConcat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = c04Var.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i = e1f.a;
                try {
                    if (oze.f0(writableDatabase, "ExoPlayerVersions")) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + strConcat);
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e) {
                    throw new DatabaseIOException(e);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new DatabaseIOException(e2);
        }
    }

    public void l(Object obj, ic8 ic8Var, w1d w1dVar, eya eyaVar) {
        synchronized (this.a) {
            try {
                ic8 ic8VarX = x(obj);
                if (ic8VarX == null) {
                    ((yr) this.b).put(obj, ic8Var);
                    ((yr) this.c).put(ic8Var, new yc3(obj, new k96(), w1dVar, eyaVar));
                } else {
                    yc3 yc3Var = (yc3) ((yr) this.c).get(ic8VarX);
                    oyb.l(yc3Var);
                    yc3Var.d = w1dVar;
                    yc3Var.e = eyaVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(SQLiteDatabase sQLiteDatabase, dw0 dw0Var) throws IOException, SQLException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        mif.b(dw0Var.e, new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(dw0Var.a));
        contentValues.put("key", dw0Var.b);
        contentValues.put("metadata", byteArray);
        String str = (String) this.o;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    public void n(ic8 ic8Var, int i, xc3 xc3Var) {
        synchronized (this.a) {
            try {
                yc3 yc3Var = (yc3) ((yr) this.c).get(ic8Var);
                if (yc3Var != null) {
                    eya eyaVar = yc3Var.g;
                    eyaVar.getClass();
                    ui5 ui5Var = new ui5(1);
                    ui5Var.b(eyaVar.a);
                    ui5Var.a(i);
                    yc3Var.g = new eya(ui5Var.e());
                    yc3Var.c.add(xc3Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public stf o() {
        try {
            return new stf(this);
        } finally {
            e13.S((e13) this.c);
            this.c = null;
            e13.U((ArrayList) this.o);
            this.o = null;
        }
    }

    public void q(yc3 yc3Var) {
        cd8 cd8Var = (cd8) ((WeakReference) this.o).get();
        if (cd8Var == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            xc3 xc3Var = (xc3) yc3Var.c.poll();
            if (xc3Var == null) {
                yc3Var.f = false;
                return;
            }
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            oze.W(cd8Var.l, new zo5(cd8Var, x(yc3Var.a), new co1(this, xc3Var, atomicBoolean2, yc3Var, atomicBoolean, 2), 19));
            atomicBoolean2.set(false);
        }
    }

    public void r(final ic8 ic8Var) {
        synchronized (this.a) {
            try {
                yc3 yc3Var = (yc3) ((yr) this.c).get(ic8Var);
                if (yc3Var == null) {
                    return;
                }
                final eya eyaVar = yc3Var.g;
                yc3Var.g = eya.b;
                yc3Var.c.add(new xc3(ic8Var, eyaVar) { // from class: vc3
                    public final /* synthetic */ ic8 b;

                    @Override // defpackage.xc3
                    public final ch7 run() {
                        cd8 cd8Var = (cd8) ((WeakReference) this.a.o).get();
                        if (cd8Var != null) {
                            cd8Var.p(this.b);
                        }
                        return bs6.b;
                    }
                });
                if (yc3Var.f) {
                    return;
                }
                yc3Var.f = true;
                q(yc3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public eya s(ic8 ic8Var) {
        synchronized (this.a) {
            try {
                yc3 yc3Var = (yc3) ((yr) this.c).get(ic8Var);
                if (yc3Var == null) {
                    return null;
                }
                return yc3Var.e;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ws6 t() {
        ws6 ws6VarJ;
        synchronized (this.a) {
            ws6VarJ = ws6.j(((yr) this.b).values());
        }
        return ws6VarJ;
    }

    @Override // defpackage.bf8
    public void u(int i, re8 re8Var, xi7 xi7Var, i78 i78Var, IOException iOException, boolean z) {
        if (T(i, re8Var)) {
            ((af8) this.b).j(xi7Var, i78Var, iOException, z);
        }
    }

    @Override // defpackage.go4
    public void v(int i, re8 re8Var) {
        if (T(i, re8Var)) {
            ((eo4) this.c).a();
        }
    }

    @Override // defpackage.go4
    public void w(int i, re8 re8Var, int i2) {
        if (T(i, re8Var)) {
            ((eo4) this.c).d(i2);
        }
    }

    public ic8 x(Object obj) {
        ic8 ic8Var;
        synchronized (this.a) {
            ic8Var = (ic8) ((yr) this.b).get(obj);
        }
        return ic8Var;
    }

    public c39 z(String str) {
        if (!((ConcurrentHashMap) this.o).containsKey(str)) {
            synchronized (this) {
                try {
                    if (!((ConcurrentHashMap) this.o).containsKey(str)) {
                        try {
                            InputStream inputStreamB = ((j39) this.a).b(str);
                            ((k39) this.b).getClass();
                            Iterator it = k39.a(inputStreamB).iterator();
                            while (it.hasNext()) {
                                ((c39) this.c).c((apa) it.next());
                            }
                            ((ConcurrentHashMap) this.o).put(str, str);
                        } catch (IllegalArgumentException | IllegalStateException e) {
                            throw new IllegalStateException("Failed to read file " + str, e);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (c39) this.c;
    }

    public nxc(t97 t97Var) {
        t97 t97Var2 = mqc.p;
        t97 t97Var3 = mqc.d;
        t97 t97Var4 = mqc.g;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var;
        this.a = t97Var4;
    }

    public nxc(cd8 cd8Var) {
        this.b = new yr();
        this.c = new yr();
        this.a = new Object();
        this.o = new WeakReference(cd8Var);
    }

    public nxc(int i) {
        switch (i) {
            case 11:
                this.a = new ija();
                this.b = new ija();
                this.c = new zna(1);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                this.b = Runtime.getRuntime();
                Method nativeLoadRuntimeMethod = t7e.getNativeLoadRuntimeMethod();
                this.c = nativeLoadRuntimeMethod;
                String strJoin = null;
                String classLoaderLdLoadLibrary = nativeLoadRuntimeMethod != null ? t7e.getClassLoaderLdLoadLibrary() : null;
                this.a = classLoaderLdLoadLibrary;
                if (classLoaderLdLoadLibrary != null) {
                    String[] strArrSplit = classLoaderLdLoadLibrary.split(":");
                    ArrayList arrayList = new ArrayList(strArrSplit.length);
                    for (String str : strArrSplit) {
                        if (!str.contains("!")) {
                            arrayList.add(str);
                        }
                    }
                    strJoin = TextUtils.join(":", arrayList);
                }
                this.o = strJoin;
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                this.a = new yr();
                this.b = new SparseArray();
                this.c = new uq7();
                this.o = new yr();
                break;
            default:
                this.b = null;
                this.c = new ArrayList();
                this.o = null;
                this.a = "";
                break;
        }
    }
}
