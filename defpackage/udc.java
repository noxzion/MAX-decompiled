package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class udc {
    public final aec a;
    public final sh b;
    public final sh c;
    public final yv8 d;
    public final tdc e;
    public final tdc f;
    public final tdc g;
    public final tdc h;
    public final yv8 i;
    public final yv8 j;

    public udc(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 19);
        this.c = new sh(oneMeRoomDatabase, 20);
        new f74(oneMeRoomDatabase, 5);
        new yv8(oneMeRoomDatabase, 28);
        this.d = new yv8(oneMeRoomDatabase, 29);
        this.e = new tdc(oneMeRoomDatabase, 0);
        this.f = new tdc(oneMeRoomDatabase, 1);
        this.g = new tdc(oneMeRoomDatabase, 2);
        this.h = new tdc(oneMeRoomDatabase, 3);
        new yv8(oneMeRoomDatabase, 23);
        this.i = new yv8(oneMeRoomDatabase, 24);
        new yv8(oneMeRoomDatabase, 25);
        this.j = new yv8(oneMeRoomDatabase, 26);
        new yv8(oneMeRoomDatabase, 27);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(defpackage.udc r24, java.lang.String r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.a(udc, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object b(defpackage.udc r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            boolean r0 = r7 instanceof defpackage.jdc
            if (r0 == 0) goto L13
            r0 = r7
            jdc r0 = (defpackage.jdc) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            jdc r0 = new jdc
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r7)
            goto L6b
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            java.lang.String r6 = r0.X
            udc r5 = r0.o
            defpackage.wx3.H(r7)
            goto L52
        L3a:
            defpackage.wx3.H(r7)
            r0.o = r5
            r0.X = r6
            r0.w0 = r4
            qdc r7 = new qdc
            r2 = 0
            r7.<init>(r5, r6, r2)
            aec r2 = r5.a
            java.lang.Object r7 = defpackage.r1g.h(r2, r7, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            r7 = 0
            r0.o = r7
            r0.X = r7
            r0.w0 = r3
            r5.getClass()
            qdc r7 = new qdc
            r2 = 1
            r7.<init>(r5, r6, r2)
            aec r5 = r5.a
            java.lang.Object r5 = defpackage.r1g.h(r5, r7, r0)
            if (r5 != r1) goto L6b
            return r1
        L6b:
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.b(udc, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object c(defpackage.udc r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.kdc
            if (r0 == 0) goto L13
            r0 = r6
            kdc r0 = (defpackage.kdc) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            kdc r0 = new kdc
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r6)
            goto L68
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            udc r5 = r0.o
            defpackage.wx3.H(r6)
            goto L51
        L38:
            defpackage.wx3.H(r6)
            r0.o = r5
            r0.Z = r4
            r5.getClass()
            pdc r6 = new pdc
            r2 = 0
            r6.<init>(r5, r2)
            aec r2 = r5.a
            java.lang.Object r6 = defpackage.r1g.h(r2, r6, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            r6 = 0
            r0.o = r6
            r0.Z = r3
            r5.getClass()
            pdc r6 = new pdc
            r2 = 1
            r6.<init>(r5, r2)
            aec r5 = r5.a
            java.lang.Object r5 = defpackage.r1g.h(r5, r6, r0)
            if (r5 != r1) goto L68
            return r1
        L68:
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.c(udc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0161 -> B:36:0x0164). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object f(defpackage.udc r26, java.util.List r27, java.util.Set r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.f(udc, java.util.List, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object g(defpackage.udc r22, java.lang.String r23, int r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.udc.g(udc, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object d(Continuation continuation) {
        pec pecVarA = pec.a(0, "SELECT * FROM chat_folder");
        return r1g.g(this.a, new CancellationSignal(), new sdc(this, pecVarA, 1), continuation);
    }

    public final ArrayList e(String str) {
        pec pecVarA = pec.a(1, "SELECT chatId FROM folder_and_chats WHERE folderId = ?");
        if (str == null) {
            pecVarA.W(1);
        } else {
            pecVarA.f(1, str);
        }
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }
}
