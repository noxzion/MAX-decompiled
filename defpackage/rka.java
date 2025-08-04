package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.webrtc.RendererCommon;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;
import ru.ok.android.externcalls.sdk.ui.FrameDecorator;
import ru.ok.android.externcalls.sdk.ui.RendererView;
import ru.ok.android.externcalls.sdk.ui.TextureViewRenderer;
import ru.ok.android.externcalls.sdk.video.DisplayLayoutSender;
import ru.ok.android.externcalls.sdk.video.VideoRender;
import ru.ok.android.externcalls.sdk.video.VideoRenderManager;

/* loaded from: classes.dex */
public final class rka implements qka {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final VideoRender o = new VideoRender();
    public final ConcurrentHashMap.KeySetView X = ConcurrentHashMap.newKeySet();

    public rka(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = t97Var3;
        this.b = t97Var;
        this.c = t97Var2;
    }

    public final Conversation c() {
        return ((bt3) this.b.getValue()).a();
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void clear() {
        ConcurrentHashMap.KeySetView keySetView = this.X;
        Iterator it = keySetView.iterator();
        while (it.hasNext()) {
            an1 an1Var = (an1) ((pka) it.next());
            an1Var.c();
            an1Var.x0 = null;
            an1Var.y0 = false;
        }
        this.o.clear();
        keySetView.clear();
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    /* renamed from: createVideoViewInstance */
    public final RendererView mo120createVideoViewInstance(Context context) {
        TextureViewRenderer textureViewRenderer = new TextureViewRenderer(context, null, 0, 6, null);
        textureViewRenderer.setId(View.generateViewId());
        textureViewRenderer.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FILL, RendererCommon.ScalingType.SCALE_ASPECT_FIT);
        return textureViewRenderer;
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void removeParticipantView(ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKey, TextureViewRenderer textureViewRenderer) {
        Conversation conversationC = c();
        if (conversationC != null) {
            VideoRender videoRender = this.o;
            if (videoRender.contains(conversationVideoTrackParticipantKey, textureViewRenderer)) {
                videoRender.removeDelegate(conversationVideoTrackParticipantKey, textureViewRenderer);
                textureViewRenderer.clearImage();
                ConversationParticipant conversationParticipant = conversationC.getParticipants().get(conversationVideoTrackParticipantKey.getParticipantId());
                if (conversationParticipant == null || !conversationParticipant.isUseable()) {
                    return;
                }
                conversationC.getVideoRenderManager().setRenderers(conversationVideoTrackParticipantKey, videoRender.asOkVideoSink(conversationVideoTrackParticipantKey));
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final ConversationVideoTrackParticipantKey getOwnVideoTrack() {
        Conversation conversationC = c();
        if (conversationC != null) {
            return new ConversationVideoTrackParticipantKey.Builder().setParticipantId(conversationC.getMe().getExternalId()).build();
        }
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public final void onCameraChanged() {
        TextureViewRenderer textureViewRenderer;
        for (pka pkaVar : this.X) {
            boolean zB = ((d11) this.a.getValue()).b();
            an1 an1Var = (an1) pkaVar;
            t8f t8fVar = an1Var.z0;
            if (t8fVar != null && t8fVar.c && (textureViewRenderer = an1Var.c) != null) {
                textureViewRenderer.setMirror(zB);
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void rebindParticipantViews() {
        Conversation conversationC = c();
        if (conversationC == null) {
            return;
        }
        for (ConversationParticipant conversationParticipant : conversationC.getParticipants()) {
            VideoRenderManager videoRenderManager = conversationC.getVideoRenderManager();
            if (conversationParticipant.isUseable()) {
                for (ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKey : videoRenderManager.getRenderers(conversationParticipant.getExternalId()).keySet()) {
                    videoRenderManager.setRenderers(conversationVideoTrackParticipantKey, this.o.asOkVideoSink(conversationVideoTrackParticipantKey));
                }
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void releaseParticipantView(RendererView rendererView) {
        ((TextureViewRenderer) rendererView).release();
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void removeOwnVideoParticipantView(RendererView rendererView) {
        removeParticipantView(((oka) ((aka) this.c.getValue())).c().a.s().b, (TextureViewRenderer) rendererView);
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void setOwnVideoParticipantView(RendererView rendererView, FrameDecorator frameDecorator) {
        setParticipantView(((oka) ((aka) this.c.getValue())).c().a.s().b, (TextureViewRenderer) rendererView);
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void setParticipantView(ConversationVideoTrackParticipantKey conversationVideoTrackParticipantKey, RendererView rendererView, FrameDecorator frameDecorator) {
        TextureViewRenderer textureViewRenderer = (TextureViewRenderer) rendererView;
        Conversation conversationC = c();
        if (conversationC == null || conversationVideoTrackParticipantKey == null) {
            return;
        }
        VideoRender videoRender = this.o;
        if (videoRender.contains(conversationVideoTrackParticipantKey, textureViewRenderer)) {
            return;
        }
        videoRender.addDelegate(conversationVideoTrackParticipantKey, textureViewRenderer);
        textureViewRenderer.setMirror(hhd.f(conversationC.getMe().getExternalId(), conversationVideoTrackParticipantKey.getParticipantId()) && conversationVideoTrackParticipantKey.getType() == w8f.a && ((d11) this.a.getValue()).b());
        VideoRenderManager videoRenderManager = conversationC.getVideoRenderManager();
        videoRenderManager.setRenderers(conversationVideoTrackParticipantKey, videoRender.asOkVideoSink(conversationVideoTrackParticipantKey));
        tc1 callRenderer = videoRenderManager.getCallRenderer();
        if (callRenderer != null) {
            RendererView.init$default(textureViewRenderer, callRenderer, null, null, 4, null);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.video.ParticipantVideoViewManager
    public final void updateDisplayLayout(Collection collection) {
        Conversation conversationC = c();
        DisplayLayoutSender displayLayoutSender = conversationC != null ? conversationC.getDisplayLayoutSender() : null;
        if (displayLayoutSender != null) {
            displayLayoutSender.sendDisplayLayouts(collection);
        }
    }
}
