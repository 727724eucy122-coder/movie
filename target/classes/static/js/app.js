/**
 * imBetter flix - MINIMALIST STUDENT PLAYER ENGINE
 * AWS S3 URL: https://bucket-414061810706-us-east-1-an.s3.us-east-1.amazonaws.com/homelander.mp4
 */

document.addEventListener('DOMContentLoaded', () => {
  if (window.lucide) window.lucide.createIcons();

  const mainVideo = document.getElementById('main-video');
  const bigPlayBtn = document.getElementById('big-play-btn');
  const btnPlayPause = document.getElementById('btn-play-pause');
  const iconPlayPause = document.getElementById('icon-play-pause');
  const btnRewind = document.getElementById('btn-rewind');
  const btnForward = document.getElementById('btn-forward');
  const btnMute = document.getElementById('btn-mute');
  const iconMute = document.getElementById('icon-mute');
  const timeReadout = document.getElementById('time-readout');
  const btnFullscreen = document.getElementById('btn-fullscreen');
  const scrubberBar = document.getElementById('scrubber-bar');
  const scrubberFill = document.getElementById('scrubber-fill');
  const videoStage = document.getElementById('video-stage');

  // Play / Pause logic
  function togglePlay() {
    if (mainVideo.paused) {
      mainVideo.play();
      bigPlayBtn.style.opacity = '0';
      bigPlayBtn.style.pointerEvents = 'none';
    } else {
      mainVideo.pause();
      bigPlayBtn.style.opacity = '1';
      bigPlayBtn.style.pointerEvents = 'auto';
    }
    updatePlayIcon();
  }

  function updatePlayIcon() {
    if (iconPlayPause) {
      iconPlayPause.setAttribute('data-lucide', mainVideo.paused ? 'play' : 'pause');
      if (window.lucide) window.lucide.createIcons();
    }
  }

  if (bigPlayBtn) bigPlayBtn.addEventListener('click', togglePlay);
  if (btnPlayPause) btnPlayPause.addEventListener('click', togglePlay);
  if (videoStage) videoStage.addEventListener('click', (e) => {
    if (e.target !== bigPlayBtn && !bigPlayBtn.contains(e.target)) {
      togglePlay();
    }
  });

  // Skip rewind/forward
  if (btnRewind) {
    btnRewind.addEventListener('click', () => {
      mainVideo.currentTime = Math.max(0, mainVideo.currentTime - 10);
    });
  }

  if (btnForward) {
    btnForward.addEventListener('click', () => {
      mainVideo.currentTime = Math.min(mainVideo.duration, mainVideo.currentTime + 10);
    });
  }

  // Mute / Unmute
  if (btnMute) {
    btnMute.addEventListener('click', () => {
      mainVideo.muted = !mainVideo.muted;
      if (iconMute) {
        iconMute.setAttribute('data-lucide', mainVideo.muted ? 'volume-x' : 'volume-2');
        if (window.lucide) window.lucide.createIcons();
      }
    });
  }

  // Format Time Helper
  function formatTime(sec) {
    if (isNaN(sec)) return "0:00";
    const m = Math.floor(sec / 60);
    const s = Math.floor(sec % 60);
    return `${m}:${s < 10 ? '0' : ''}${s}`;
  }

  // Time & Progress Update
  mainVideo.addEventListener('timeupdate', () => {
    if (!isNaN(mainVideo.duration)) {
      const pct = (mainVideo.currentTime / mainVideo.duration) * 100;
      if (scrubberFill) scrubberFill.style.width = `${pct}%`;
      if (timeReadout) timeReadout.textContent = `${formatTime(mainVideo.currentTime)} / ${formatTime(mainVideo.duration)}`;
    }
  });

  // Scrubber seeking
  if (scrubberBar) {
    scrubberBar.addEventListener('click', (e) => {
      const rect = scrubberBar.getBoundingClientRect();
      const pos = (e.clientX - rect.left) / rect.width;
      mainVideo.currentTime = pos * mainVideo.duration;
    });
  }

  // Fullscreen
  if (btnFullscreen) {
    btnFullscreen.addEventListener('click', () => {
      if (!document.fullscreenElement) {
        videoStage.requestFullscreen().catch(err => console.log("FS Error:", err));
      } else {
        document.exitFullscreen().catch(() => {});
      }
    });
  }

  // Hotkeys
  document.addEventListener('keydown', (e) => {
    if (e.key === ' ' || e.key === 'k') {
      e.preventDefault();
      togglePlay();
    } else if (e.key === 'f') {
      btnFullscreen.click();
    } else if (e.key === 'm') {
      btnMute.click();
    }
  });
});
