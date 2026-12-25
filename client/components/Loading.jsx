"use client";

import React from "react";
import dynamic from "next/dynamic";
import loading from "@/animations/loading.json";

// lottie-web touches `document` on import, so load it only in the browser
const Lottie = dynamic(() => import("lottie-react"), { ssr: false });

const Loading = () => {
  return (
    <Lottie
      animationData={loading}
      className="w-[2rem] h-[2rem] sm:w-[2.5rem] sm:h-[2.5rem] m-auto"
    />
  );
};

export default Loading;

// responsive
