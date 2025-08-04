package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class tq4 implements g1e {
    public final /* synthetic */ int a = 1;
    public final List b;

    public tq4(List list) {
        this.b = list;
    }

    @Override // defpackage.g1e
    public final int h(long j) {
        switch (this.a) {
            case 0:
                break;
            default:
                if (j < 0) {
                }
                break;
        }
        return -1;
    }

    @Override // defpackage.g1e
    public final long k(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                swb.e(i == 0);
                break;
        }
        return 0L;
    }

    @Override // defpackage.g1e
    public final List q(long j) {
        switch (this.a) {
            case 0:
                return this.b;
            default:
                return j >= 0 ? this.b : Collections.emptyList();
        }
    }

    @Override // defpackage.g1e
    public final int u() {
        switch (this.a) {
        }
        return 1;
    }

    public tq4(ArrayList arrayList) {
        this.b = Collections.unmodifiableList(arrayList);
    }
}
