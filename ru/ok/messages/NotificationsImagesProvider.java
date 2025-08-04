package ru.ok.messages;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import defpackage.aq9;
import defpackage.at7;
import defpackage.bd5;
import defpackage.bw4;
import defpackage.cd5;
import defpackage.ci4;
import defpackage.ir6;
import defpackage.js;
import defpackage.kcc;
import defpackage.lp;
import defpackage.m54;
import defpackage.mcc;
import defpackage.ngd;
import defpackage.o2a;
import defpackage.ov0;
import defpackage.p0e;
import defpackage.sr6;
import defpackage.tr6;
import defpackage.udd;
import defpackage.ur6;
import defpackage.vl;
import defpackage.xs7;
import defpackage.zh4;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/messages/NotificationsImagesProvider;", "Landroid/content/ContentProvider;", "<init>", "()V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class NotificationsImagesProvider extends ContentProvider {
    public static final UriMatcher a;

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        uriMatcher.addURI("one.me.android.notifications", "message_image/*/*", 1);
        a = uriMatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(ru.ok.messages.NotificationsImagesProvider r7, defpackage.ov0 r8, defpackage.ou3 r9, kotlin.coroutines.Continuation r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof defpackage.yp9
            if (r0 == 0) goto L16
            r0 = r10
            yp9 r0 = (defpackage.yp9) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.x0 = r1
            goto L1b
        L16:
            yp9 r0 = new yp9
            r0.<init>(r7, r10)
        L1b:
            java.lang.Object r10 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            ou3 r7 = r0.Y
            ov0 r8 = r0.X
            ru.ok.messages.NotificationsImagesProvider r9 = r0.o
            defpackage.wx3.H(r10)
            r6 = r9
            r9 = r7
            r7 = r6
            goto L3e
        L33:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3b:
            defpackage.wx3.H(r10)
        L3e:
            boolean r10 = defpackage.n1g.A(r9)
            if (r10 == 0) goto L66
            r7.getClass()
            java.io.File r10 = b(r8)
            if (r10 == 0) goto L55
            boolean r2 = r10.exists()
            if (r2 == 0) goto L55
            r1 = r10
            goto L67
        L55:
            r0.o = r7
            r0.X = r8
            r0.Y = r9
            r0.x0 = r3
            r4 = 100
            java.lang.Object r10 = defpackage.ek8.q(r4, r0)
            if (r10 != r1) goto L3e
            goto L67
        L66:
            r1 = 0
        L67:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.messages.NotificationsImagesProvider.a(ru.ok.messages.NotificationsImagesProvider, ov0, ou3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static File b(ov0 ov0Var) {
        bd5 bd5VarC = ((ci4) ((cd5) ((zh4) ir6.g().d.get()).a.getValue())).c(ov0Var);
        if (!(bd5VarC instanceof bd5)) {
            bd5VarC = null;
        }
        if (bd5VarC != null) {
            return bd5VarC.a;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String[] getStreamTypes(Uri uri, String str) {
        if (p0e.Q(str, "*/", false) || p0e.Q(str, "image/", false)) {
            return new String[]{"image/jpeg", "image/png", "image/webp"};
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws NumberFormatException, FileNotFoundException {
        List<String> pathSegments;
        Object kccVar;
        if (!"r".equals(str)) {
            throw new SecurityException("Only read mode is supported");
        }
        if (a.match(uri) != 1 || (pathSegments = uri.getPathSegments()) == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("Wrong uri");
        }
        List<String> pathSegments2 = uri.getPathSegments();
        String str2 = pathSegments2.get(1);
        if (str2 == null) {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            throw new FileNotFoundException("Failed");
        }
        String str3 = pathSegments2.get(2);
        if (str3 == null) {
            throw new FileNotFoundException("Failed");
        }
        boolean z = Boolean.parseBoolean(str3);
        Uri uriX = at7.x(str2);
        if (js.y(uriX, getContext(), ((o2a) vl.b()).g())) {
            udd.s("ru.ok.messages.NotificationsImagesProvider", "openFile: failed, internal uri=" + uri, null);
            throw new SecurityException("Internal uri detected");
        }
        ur6 ur6VarD = ur6.d(uriX);
        ur6VarD.b = sr6.DISK_CACHE;
        tr6 tr6VarA = ur6VarD.a();
        m54 m54VarP = m54.p();
        m54VarP.getClass();
        ngd ngdVarO = m54VarP.o(tr6VarA.b);
        File fileB = b(ngdVarO);
        if (!lp.n(fileB) && z) {
            try {
                kccVar = (File) xs7.M(bw4.a, new aq9(this, uriX, ngdVarO, null));
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            Throwable thA = mcc.a(kccVar);
            if (thA != null) {
                udd.s("ru.ok.messages.NotificationsImagesProvider", "fetchUriOnDiskSync: failed", thA);
                throw new FileNotFoundException("Download failed");
            }
            fileB = (File) kccVar;
        }
        if (fileB != null) {
            return ParcelFileDescriptor.open(fileB, 268435456);
        }
        udd.q("ru.ok.messages.NotificationsImagesProvider", "openFile: no image in cache, loadFromNetwork=" + z);
        throw new FileNotFoundException("Failed");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
