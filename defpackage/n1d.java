package defpackage;

import android.database.Cursor;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class n1d extends c0d implements tna {
    public static WeakReference Z = new WeakReference(null);
    public final md4 X;
    public final String Y;
    public final long b;
    public final long c;
    public int o;

    public n1d(long j, long j2, int i, md4 md4Var) {
        this.b = j;
        this.c = j2;
        this.o = i;
        this.X = md4Var;
        String strName = md4Var.name();
        StringBuilder sbK = hr1.k(j, "TaskSyncChatHistory(#", ",");
        sbK.append(j2);
        sbK.append(",");
        sbK.append(strName);
        sbK.append(")");
        this.Y = sbK.toString();
    }

    @Override // defpackage.tna
    public final int e() {
        m54 m54Var;
        udd.q(this.Y, "onPreExecute");
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        if (!((ad3) d0dVar.E.getValue()).e()) {
            return 2;
        }
        jee jeeVarR = r();
        una unaVar = una.C0;
        lee leeVar = lee.o;
        mee meeVarB = ((hz3) ((a04) jeeVarR.a.get())).f.b();
        List listSingletonList = Collections.singletonList(unaVar);
        List<lee> listSingletonList2 = Collections.singletonList(leeVar);
        meeVarB.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT id FROM tasks WHERE type in (");
        int size = listSingletonList.size();
        a06.e(sb, size);
        sb.append(") AND status in (");
        int size2 = listSingletonList2.size();
        a06.e(sb, size2);
        sb.append(")");
        pec pecVarA = pec.a(size2 + size, sb.toString());
        Iterator it = listSingletonList.iterator();
        int i = 1;
        while (true) {
            boolean zHasNext = it.hasNext();
            m54Var = meeVarB.c;
            if (!zHasNext) {
                break;
            }
            una unaVar2 = (una) it.next();
            m54Var.getClass();
            pecVarA.j(i, unaVar2.a);
            i++;
        }
        int i2 = size + 1;
        for (lee leeVar2 : listSingletonList2) {
            m54Var.getClass();
            pecVarA.j(i2, leeVar2.a);
            i2++;
        }
        aec aecVar = meeVarB.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
            }
            cursorO.close();
            pecVarA.m();
            return arrayList.isEmpty() ^ true ? 2 : 1;
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !n1d.class.equals(obj.getClass())) {
            return false;
        }
        n1d n1dVar = (n1d) obj;
        return this.c == n1dVar.c && this.X == n1dVar.X;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.q(this.Y, "removeTask");
        r().d(this.b);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.SyncChatHistory syncChatHistory = new Tasks.SyncChatHistory();
        syncChatHistory.taskId = this.b;
        syncChatHistory.chatId = this.c;
        syncChatHistory.count = this.o;
        syncChatHistory.itemTypeId = this.X.a;
        udd.q(this.Y, "toByteArray");
        return gr8.toByteArray(syncChatHistory);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.b;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.C0;
    }

    public final int hashCode() {
        int iHashCode = n1d.class.getName().hashCode() * 31;
        long j = this.c;
        return this.X.hashCode() + ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31);
    }

    @Override // defpackage.c0d
    public final ExecutorService k(x4a x4aVar, vf4 vf4Var) {
        ExecutorService executorServiceE;
        int iMax;
        ExecutorService executorService = (ExecutorService) Z.get();
        if (executorService != null) {
            return executorService;
        }
        synchronized (n1d.class) {
            try {
                executorServiceE = (ExecutorService) Z.get();
                if (executorServiceE == null) {
                    int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                    int iOrdinal = vf4Var.ordinal();
                    if (iOrdinal == 0) {
                        iMax = Math.max(4, iAvailableProcessors - 1);
                    } else if (iOrdinal == 1) {
                        iMax = Math.max(8, iAvailableProcessors);
                    } else {
                        if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        iMax = Math.max(12, iAvailableProcessors);
                    }
                    k77[] k77VarArr = x4a.p;
                    executorServiceE = x4aVar.e(0, "sync-chat-history", iMax, 5);
                    Z = new WeakReference(executorServiceE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return executorServiceE;
    }

    public final String toString() {
        return this.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0385  */
    @Override // defpackage.c0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n1d.x():void");
    }

    public final void y() {
        String str = this.Y;
        udd.q(str, "finishTask");
        udd.q(str, "removeTask");
        r().d(this.b);
        o1d.y(u());
    }
}
