package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class gy1 implements h1e, g1e {
    public final /* synthetic */ int a;
    public final List b;

    public /* synthetic */ gy1(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final int h(long j) {
        switch (this.a) {
            case 0:
                if (j < 0) {
                }
                break;
        }
        return -1;
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final long k(int i) {
        switch (this.a) {
            case 0:
                oyb.d(i == 0);
                break;
        }
        return 0L;
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final List q(long j) {
        switch (this.a) {
            case 0:
                return j >= 0 ? this.b : Collections.emptyList();
            default:
                return this.b;
        }
    }

    @Override // defpackage.h1e, defpackage.g1e
    public final int u() {
        switch (this.a) {
        }
        return 1;
    }
}
