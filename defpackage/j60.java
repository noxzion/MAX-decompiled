package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class j60 implements pg6 {
    public final Object X;
    public long a;
    public long b;
    public long c;
    public final Object o;

    public j60(t97 t97Var, long j, long j2, long j3, Set set) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.o = set;
        this.X = t97Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.util.ArrayList r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j60.a(java.util.ArrayList, int, int):void");
    }

    @Override // defpackage.pg6
    public og6 k() {
        bb2 bb2Var = new bb2(this, null);
        bw4 bw4Var = bw4.a;
        i22 i22Var = (i22) xs7.M(bw4Var, bb2Var);
        return new cb2((b62) xs7.M(bw4Var, new db2(this, i22Var, null)), i22Var, this);
    }

    public j60(long j) {
        this.o = new ArrayList();
        this.X = new ArrayList();
        Collections.emptyList();
        this.c = j;
        this.a = 14400000L;
        this.b = 10;
    }

    public j60(AudioTrack audioTrack) {
        this.o = audioTrack;
        this.X = new AudioTimestamp();
    }
}
