package androidx.recyclerview.widget;

import defpackage.b7c;
import defpackage.gt8;
import defpackage.s6c;
import defpackage.udd;
import defpackage.y19;
import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0014¢\u0006\u0004\b \u0010\u001f¨\u0006#"}, d2 = {"Landroidx/recyclerview/widget/MessagesRecyclerViewPool;", "Landroidx/recyclerview/widget/b;", "<init>", "()V", "", "viewType", "Ls6c;", "getScrapDataForType", "(I)Ls6c;", "max", "Ljue;", "setMaxRecycledViews", "(II)V", "Lb7c;", "getRecycledView", "(I)Lb7c;", "getRecycledViewCount", "(I)I", "scrap", "putRecycledView", "(Lb7c;)V", "", "createTimeNs", "factorInCreateTime", "(IJ)V", "bindTimeNs", "factorInBindTime", "approxCurrentNs", "deadlineNs", "", "willCreateInTime", "(IJJ)Z", "willBindInTime", "Companion", "y19", "message-list_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class MessagesRecyclerViewPool extends b {
    public static final y19 Companion = new y19();
    private static boolean ENABLED;

    public MessagesRecyclerViewPool() {
        ENABLED = true;
        setMaxRecycledViews(0, 10);
        setMaxRecycledViews(536870913, 20);
        setMaxRecycledViews(536870920, 10);
        setMaxRecycledViews(536870928, 10);
        setMaxRecycledViews(536870944, 10);
        setMaxRecycledViews(536870914, 10);
        setMaxRecycledViews(536870916, 10);
        setMaxRecycledViews(536870976, 10);
        setMaxRecycledViews(536871040, 10);
        setMaxRecycledViews(536871168, 10);
        setMaxRecycledViews(536871424, 10);
        setMaxRecycledViews(536875008, 10);
        setMaxRecycledViews(536936448, 10);
    }

    private final s6c getScrapDataForType(int viewType) {
        int i = viewType & (-2013265921);
        s6c s6cVar = this.mScrap.get(i);
        if (s6cVar != null) {
            return s6cVar;
        }
        s6c s6cVar2 = new s6c();
        this.mScrap.put(i, s6cVar2);
        return s6cVar2;
    }

    @Override // androidx.recyclerview.widget.b
    public void factorInBindTime(int viewType, long bindTimeNs) {
        s6c scrapDataForType = getScrapDataForType(viewType);
        scrapDataForType.d = runningAverage(scrapDataForType.d, bindTimeNs);
    }

    @Override // androidx.recyclerview.widget.b
    public void factorInCreateTime(int viewType, long createTimeNs) {
        s6c scrapDataForType = getScrapDataForType(viewType);
        scrapDataForType.c = runningAverage(scrapDataForType.c, createTimeNs);
    }

    @Override // androidx.recyclerview.widget.b
    public b7c getRecycledView(int viewType) {
        int size;
        s6c s6cVar = this.mScrap.get(viewType & (-2013265921));
        if (s6cVar == null) {
            return null;
        }
        ArrayList arrayList = s6cVar.a;
        if (!(!arrayList.isEmpty()) || arrayList.size() - 1 < 0) {
            return null;
        }
        while (true) {
            int i = size - 1;
            if (!((b7c) arrayList.get(size)).l()) {
                b7c b7cVar = (b7c) arrayList.remove(size);
                boolean z = b7cVar instanceof gt8;
                return b7cVar;
            }
            if (i < 0) {
                return null;
            }
            size = i;
        }
    }

    public int getRecycledViewCount(int viewType) {
        return getScrapDataForType(viewType).a.size();
    }

    @Override // androidx.recyclerview.widget.b
    public void putRecycledView(b7c scrap) {
        ArrayList arrayList = getScrapDataForType(scrap.Y).a;
        if (this.mScrap.get(scrap.Y & (-2013265921)).b <= arrayList.size()) {
            udd.T("MessagesRecyclerViewPool", "could not add " + scrap, new Object[0]);
        } else {
            scrap.u();
            if (scrap instanceof gt8) {
            }
            arrayList.add(scrap);
        }
    }

    @Override // androidx.recyclerview.widget.b
    public void setMaxRecycledViews(int viewType, int max) {
        s6c scrapDataForType = getScrapDataForType(viewType);
        scrapDataForType.b = max;
        ArrayList arrayList = scrapDataForType.a;
        while (arrayList.size() > max) {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    @Override // androidx.recyclerview.widget.b
    public boolean willBindInTime(int viewType, long approxCurrentNs, long deadlineNs) {
        long j = getScrapDataForType(viewType).d;
        return j == 0 || approxCurrentNs + j < deadlineNs;
    }

    @Override // androidx.recyclerview.widget.b
    public boolean willCreateInTime(int viewType, long approxCurrentNs, long deadlineNs) {
        long j = getScrapDataForType(viewType).c;
        return j == 0 || approxCurrentNs + j < deadlineNs;
    }
}
