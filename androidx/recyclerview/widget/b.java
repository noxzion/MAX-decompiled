package androidx.recyclerview.widget;

import android.util.SparseArray;
import defpackage.b7c;
import defpackage.f6c;
import defpackage.l0b;
import defpackage.s6c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public class b {
    private static final int DEFAULT_MAX_SCRAP = 5;
    SparseArray<s6c> mScrap = new SparseArray<>();
    int mAttachCountForClearing = 0;
    Set<f6c> mAttachedAdaptersForPoolingContainer = Collections.newSetFromMap(new IdentityHashMap());

    public void attach() {
        this.mAttachCountForClearing++;
    }

    public void attachForPoolingContainer(f6c f6cVar) {
        this.mAttachedAdaptersForPoolingContainer.add(f6cVar);
    }

    public void clear() {
        for (int i = 0; i < this.mScrap.size(); i++) {
            s6c s6cVarValueAt = this.mScrap.valueAt(i);
            Iterator it = s6cVarValueAt.a.iterator();
            while (it.hasNext()) {
                l0b.a(((b7c) it.next()).a);
            }
            s6cVarValueAt.a.clear();
        }
    }

    public void detach() {
        this.mAttachCountForClearing--;
    }

    public void detachForPoolingContainer(f6c f6cVar, boolean z) {
        this.mAttachedAdaptersForPoolingContainer.remove(f6cVar);
        if (this.mAttachedAdaptersForPoolingContainer.size() != 0 || z) {
            return;
        }
        for (int i = 0; i < this.mScrap.size(); i++) {
            SparseArray<s6c> sparseArray = this.mScrap;
            ArrayList arrayList = sparseArray.get(sparseArray.keyAt(i)).a;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                l0b.a(((b7c) arrayList.get(i2)).a);
            }
        }
    }

    public void factorInBindTime(int i, long j) {
        s6c scrapDataForType = getScrapDataForType(i);
        scrapDataForType.d = runningAverage(scrapDataForType.d, j);
    }

    public void factorInCreateTime(int i, long j) {
        s6c scrapDataForType = getScrapDataForType(i);
        scrapDataForType.c = runningAverage(scrapDataForType.c, j);
    }

    public b7c getRecycledView(int i) {
        s6c s6cVar = this.mScrap.get(i);
        if (s6cVar == null) {
            return null;
        }
        ArrayList arrayList = s6cVar.a;
        if (arrayList.isEmpty()) {
            return null;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!((b7c) arrayList.get(size)).l()) {
                return (b7c) arrayList.remove(size);
            }
        }
        return null;
    }

    public final s6c getScrapDataForType(int i) {
        s6c s6cVar = this.mScrap.get(i);
        if (s6cVar != null) {
            return s6cVar;
        }
        s6c s6cVar2 = new s6c();
        this.mScrap.put(i, s6cVar2);
        return s6cVar2;
    }

    public void onAdapterChanged(f6c f6cVar, f6c f6cVar2, boolean z) {
        if (f6cVar != null) {
            detach();
        }
        if (!z && this.mAttachCountForClearing == 0) {
            clear();
        }
        if (f6cVar2 != null) {
            attach();
        }
    }

    public void putRecycledView(b7c b7cVar) {
        int i = b7cVar.Y;
        ArrayList arrayList = getScrapDataForType(i).a;
        if (this.mScrap.get(i).b <= arrayList.size()) {
            l0b.a(b7cVar.a);
        } else {
            if (RecyclerView.P1 && arrayList.contains(b7cVar)) {
                throw new IllegalArgumentException("this scrap item already exists");
            }
            b7cVar.u();
            arrayList.add(b7cVar);
        }
    }

    public long runningAverage(long j, long j2) {
        if (j == 0) {
            return j2;
        }
        return (j2 / 4) + ((j / 4) * 3);
    }

    public void setMaxRecycledViews(int i, int i2) {
        s6c scrapDataForType = getScrapDataForType(i);
        scrapDataForType.b = i2;
        ArrayList arrayList = scrapDataForType.a;
        while (arrayList.size() > i2) {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public int size() {
        int size = 0;
        for (int i = 0; i < this.mScrap.size(); i++) {
            ArrayList arrayList = this.mScrap.valueAt(i).a;
            if (arrayList != null) {
                size = arrayList.size() + size;
            }
        }
        return size;
    }

    public boolean willBindInTime(int i, long j, long j2) {
        long j3 = getScrapDataForType(i).d;
        return j3 == 0 || j + j3 < j2;
    }

    public boolean willCreateInTime(int i, long j, long j2) {
        long j3 = getScrapDataForType(i).c;
        return j3 == 0 || j + j3 < j2;
    }
}
