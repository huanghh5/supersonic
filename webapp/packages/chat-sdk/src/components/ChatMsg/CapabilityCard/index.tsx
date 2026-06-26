import React from 'react';
import { PREFIX_CLS } from '../../../common/constants';
import { MsgDataType } from '../../../common/type';
import Message from '../Message';

type Props = {
  data: MsgDataType;
  onSendMsg?: (msg: string) => void;
};

// 兼容字符串或 { name } 对象两种数据形态
const getItemText = (item: any): string => {
  if (typeof item === 'string') {
    return item;
  }
  return item?.name ?? item?.text ?? '';
};

const CapabilityCard: React.FC<Props> = ({ data, onSendMsg }) => {
  const prefixCls = `${PREFIX_CLS}-capability-card`;

  const { dimensions = [], metrics = [], examples = [] } = data.chatContext?.properties?.capabilityInfo || {};

  const hasStructured = dimensions.length > 0 || metrics.length > 0 || examples.length > 0;

  // 兜底：无结构化数据时直接展示文本
  if (!hasStructured) {
    return (
      <Message position="left" queryMode="PLAIN_TEXT">
        <div className="plain-text-content">{data.textResult}</div>
      </Message>
    );
  }

  const renderTags = (items: any[]) =>
    items.map((item, index) => {
      const text = getItemText(item);
      if (!text) {
        return null;
      }
      return (
        <span key={index} className={`${prefixCls}-tag`}>
          {text}
        </span>
      );
    });

  return (
    <Message position="left" queryMode="PLAIN_TEXT">
      <div className={prefixCls}>
        <div className={`${prefixCls}-top-bar`}>
          <div className={`${prefixCls}-title`}>能力说明</div>
        </div>
        <div className={`${prefixCls}-body`}>
          {metrics.length > 0 && (
            <div className={`${prefixCls}-section`}>
              <div className={`${prefixCls}-section-title`}>可查指标</div>
              <div className={`${prefixCls}-section-content`}>{renderTags(metrics)}</div>
            </div>
          )}
          {dimensions.length > 0 && (
            <div className={`${prefixCls}-section`}>
              <div className={`${prefixCls}-section-title`}>可查维度</div>
              <div className={`${prefixCls}-section-content`}>{renderTags(dimensions)}</div>
            </div>
          )}
          {examples.length > 0 && (
            <div className={`${prefixCls}-section`}>
              <div className={`${prefixCls}-section-title`}>示例问题</div>
              <div className={`${prefixCls}-section-content`}>
                {examples.map((example, index) => {
                  const text = getItemText(example);
                  if (!text) {
                    return null;
                  }
                  return (
                    <span
                      key={index}
                      className={`${prefixCls}-example`}
                      onClick={() => onSendMsg?.(text)}
                    >
                      {text}
                    </span>
                  );
                })}
              </div>
            </div>
          )}
        </div>
      </div>
    </Message>
  );
};

export default CapabilityCard;
